package com.example.ui

import android.app.Application
import android.content.Intent
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.PicBdApplication
import com.example.R
import com.example.data.catalog.PhotoCatalog
import com.example.data.local.DownloadRecordEntity
import com.example.data.local.UploadedPhotoEntity
import com.example.data.local.UserSettings
import com.example.data.model.PhotoCategory
import com.example.data.model.PhotoItem
import com.example.data.model.WallpaperTarget
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DetailActionUiState(
    val isDownloading: Boolean = false,
    val isSettingWallpaper: Boolean = false,
    val isSharing: Boolean = false
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val app = application as PicBdApplication
    private val repository = app.photoRepository
    private val preferences = app.preferencesRepository
    private val mediaHelper = app.mediaActionsHelper

    private val _selectedCategory = MutableStateFlow(PhotoCategory.ALL)
    val selectedCategory: StateFlow<PhotoCategory> = _selectedCategory.asStateFlow()

    private val _homeSearchQuery = MutableStateFlow("")
    val homeSearchQuery: StateFlow<String> = _homeSearchQuery.asStateFlow()

    private val _exploreSearchQuery = MutableStateFlow("")
    val exploreSearchQuery: StateFlow<String> = _exploreSearchQuery.asStateFlow()

    private val _detailActionState = MutableStateFlow(DetailActionUiState())
    val detailActionState: StateFlow<DetailActionUiState> = _detailActionState.asStateFlow()

    private val _isPublishing = MutableStateFlow(false)
    val isPublishing: StateFlow<Boolean> = _isPublishing.asStateFlow()

    private val _messages = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val messages: SharedFlow<String> = _messages.asSharedFlow()

    val favoriteIds: StateFlow<Set<String>> = repository.favoriteIds
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val favoritePhotos: StateFlow<List<PhotoItem>> = repository.favorites
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val downloadHistory: StateFlow<List<DownloadRecordEntity>> = repository.downloadHistory
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val uploadedPhotos: StateFlow<List<PhotoItem>> = repository.uploadedPhotos
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allPhotos: StateFlow<List<PhotoItem>> = uploadedPhotos
        .map { uploaded -> uploaded + PhotoCatalog.homeFeed }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), PhotoCatalog.homeFeed)

    val userSettings: StateFlow<UserSettings> = preferences.userSettings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserSettings())

    val homePhotos: StateFlow<List<PhotoItem>> = combine(
        _selectedCategory,
        _homeSearchQuery,
        uploadedPhotos
    ) { category, query, uploaded ->
        repository.getPhotos(category, query, uploaded)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        repository.getPhotos(PhotoCategory.ALL, "")
    )

    val searchResults: StateFlow<List<PhotoItem>> = combine(
        _exploreSearchQuery,
        uploadedPhotos
    ) { query, uploaded ->
        repository.getPhotos(PhotoCategory.ALL, query, uploaded)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        repository.getPhotos(PhotoCategory.ALL, "")
    )

    fun selectCategory(category: PhotoCategory) {
        _selectedCategory.value = category
    }

    fun updateHomeSearch(query: String) {
        _homeSearchQuery.value = query
    }

    fun updateExploreSearch(query: String) {
        _exploreSearchQuery.value = query
    }

    fun submitExploreSearch(query: String) {
        _exploreSearchQuery.value = query
        if (query.isNotBlank()) {
            viewModelScope.launch {
                preferences.addSearchQuery(query)
            }
        }
    }

    fun clearSearchHistory() {
        viewModelScope.launch {
            preferences.clearSearchHistory()
        }
    }

    fun getPhotoById(photoId: String): PhotoItem? =
        repository.getPhotoById(photoId, uploadedPhotos.value)

    fun getRelatedPhotos(photo: PhotoItem): List<PhotoItem> =
        repository.getRelatedPhotos(photo, uploadedPhotos.value)

    fun publishAdminPhoto(
        uri: Uri,
        title: String,
        category: PhotoCategory,
        onPublished: () -> Unit
    ) {
        if (_isPublishing.value) return
        val cleanTitle = title.trim()
        if (cleanTitle.isEmpty() || category == PhotoCategory.ALL) {
            _messages.tryEmit(app.getString(R.string.admin_validation_missing))
            return
        }
        viewModelScope.launch {
            _isPublishing.value = true
            val result = mediaHelper.savePickedImageLocally(uri)
            result.onSuccess { (filePath, aspectRatio) ->
                val entity = UploadedPhotoEntity(
                    photoId = "admin_${System.currentTimeMillis()}",
                    title = cleanTitle,
                    categoryId = category.id,
                    localFilePath = filePath,
                    aspectRatio = aspectRatio
                )
                repository.publishUploadedPhoto(entity)
                val catLabel = app.getString(category.labelRes)
                _messages.tryEmit(app.getString(R.string.admin_published_msg, catLabel))
                onPublished()
            }.onFailure {
                _messages.tryEmit(app.getString(R.string.admin_upload_error))
            }
            _isPublishing.value = false
        }
    }

    fun deleteAdminPhoto(photo: PhotoItem) {
        viewModelScope.launch {
            repository.deleteUploadedPhoto(photo)
            mediaHelper.deleteLocalImage(photo.localFilePath)
            _messages.tryEmit(app.getString(R.string.admin_deleted_msg))
        }
    }

    fun toggleFavorite(photo: PhotoItem) {
        val currentlyFav = favoriteIds.value.contains(photo.id)
        viewModelScope.launch {
            repository.toggleFavorite(photo, currentlyFav)
            val msgRes = if (currentlyFav) {
                R.string.msg_removed_favorite
            } else {
                R.string.msg_added_favorite
            }
            _messages.tryEmit(app.getString(msgRes))
        }
    }

    fun downloadPhoto(photo: PhotoItem) {
        if (_detailActionState.value.isDownloading) return
        viewModelScope.launch {
            _detailActionState.value = _detailActionState.value.copy(isDownloading = true)
            val highQuality = userSettings.value.hdDownloads
            val result = mediaHelper.downloadToGallery(photo, highQuality)
            result.onSuccess {
                repository.recordDownload(photo)
                _messages.tryEmit(app.getString(R.string.msg_saved_gallery))
            }.onFailure {
                _messages.tryEmit(app.getString(R.string.msg_download_failed))
            }
            _detailActionState.value = _detailActionState.value.copy(isDownloading = false)
        }
    }

    fun setWallpaper(photo: PhotoItem, target: WallpaperTarget) {
        if (_detailActionState.value.isSettingWallpaper) return
        viewModelScope.launch {
            _detailActionState.value = _detailActionState.value.copy(isSettingWallpaper = true)
            val result = mediaHelper.setAsWallpaper(photo, target)
            result.onSuccess {
                _messages.tryEmit(app.getString(R.string.msg_wallpaper_set))
            }.onFailure {
                _messages.tryEmit(app.getString(R.string.msg_wallpaper_failed))
            }
            _detailActionState.value = _detailActionState.value.copy(isSettingWallpaper = false)
        }
    }

    fun sharePhoto(photo: PhotoItem, onIntentReady: (Intent) -> Unit) {
        if (_detailActionState.value.isSharing) return
        viewModelScope.launch {
            _detailActionState.value = _detailActionState.value.copy(isSharing = true)
            val result = mediaHelper.createShareIntent(photo)
            result.onSuccess { intent ->
                onIntentReady(intent)
            }.onFailure {
                _messages.tryEmit(app.getString(R.string.msg_share_failed))
            }
            _detailActionState.value = _detailActionState.value.copy(isSharing = false)
        }
    }

    fun updateDisplayName(name: String) {
        viewModelScope.launch {
            preferences.updateDisplayName(name)
        }
    }

    fun setHdDownloads(enabled: Boolean) {
        viewModelScope.launch {
            preferences.setHdDownloads(enabled)
        }
    }

    fun clearAllFavorites() {
        viewModelScope.launch {
            repository.clearAllFavorites()
        }
    }

    fun clearDownloadHistory() {
        viewModelScope.launch {
            repository.clearDownloadHistory()
        }
    }

    fun emitMessage(message: String) {
        _messages.tryEmit(message)
    }
}
