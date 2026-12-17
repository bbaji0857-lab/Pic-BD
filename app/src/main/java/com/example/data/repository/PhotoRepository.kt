package com.example.data.repository

import com.example.data.catalog.PhotoCatalog
import com.example.data.local.DownloadRecordEntity
import com.example.data.local.FavoritePhotoEntity
import com.example.data.local.PicBdDao
import com.example.data.local.UploadedPhotoEntity
import com.example.data.model.PhotoCategory
import com.example.data.model.PhotoItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PhotoRepository(private val dao: PicBdDao) {

    val favorites: Flow<List<PhotoItem>> = dao.getAllFavorites().map { entities ->
        entities.map { it.toPhotoItem() }
    }

    val favoriteIds: Flow<Set<String>> = dao.getFavoriteIds().map { it.toSet() }

    val downloadHistory: Flow<List<DownloadRecordEntity>> = dao.getDownloadHistory()

    val uploadedPhotos: Flow<List<PhotoItem>> = dao.getAllUploadedPhotos().map { entities ->
        entities.map { it.toPhotoItem() }
    }

    fun getPhotos(
        category: PhotoCategory,
        query: String,
        uploaded: List<PhotoItem> = emptyList()
    ): List<PhotoItem> {
        return filterAndCombinePhotos(
            category = category,
            query = query,
            uploaded = uploaded
        )
    }

    fun getPhotoById(id: String, uploaded: List<PhotoItem> = emptyList()): PhotoItem? {
        return uploaded.firstOrNull { it.id == id } ?: PhotoCatalog.findById(id)
    }

    fun getRelatedPhotos(
        photo: PhotoItem,
        uploaded: List<PhotoItem> = emptyList()
    ): List<PhotoItem> {
        return (uploaded + PhotoCatalog.items)
            .filter { it.category == photo.category && it.id != photo.id }
    }

    suspend fun toggleFavorite(photo: PhotoItem, currentlyFavorite: Boolean) {
        if (currentlyFavorite) {
            dao.deleteFavoriteById(photo.id)
        } else {
            dao.insertFavorite(
                FavoritePhotoEntity(
                    photoId = photo.id,
                    title = photo.title,
                    categoryId = photo.category.id,
                    unsplashPhotoId = photo.unsplashPhotoId,
                    aspectRatio = photo.aspectRatio,
                    author = photo.author,
                    baseDownloads = photo.baseDownloads,
                    localFilePath = photo.localFilePath
                )
            )
        }
    }

    suspend fun recordDownload(photo: PhotoItem) {
        dao.insertDownload(
            DownloadRecordEntity(
                photoId = photo.id,
                title = photo.title,
                categoryId = photo.category.id,
                unsplashPhotoId = photo.unsplashPhotoId,
                aspectRatio = photo.aspectRatio,
                author = photo.author,
                localFilePath = photo.localFilePath
            )
        )
    }

    suspend fun publishUploadedPhoto(photo: UploadedPhotoEntity) {
        dao.insertUploadedPhoto(photo)
    }

    suspend fun deleteUploadedPhoto(photo: PhotoItem) {
        dao.deleteUploadedPhotoById(photo.id)
        dao.deleteFavoriteById(photo.id)
    }

    suspend fun clearAllFavorites() = dao.clearAllFavorites()

    suspend fun clearDownloadHistory() = dao.clearDownloadHistory()

    companion object {
        fun filterAndCombinePhotos(
            category: PhotoCategory,
            query: String,
            uploaded: List<PhotoItem>
        ): List<PhotoItem> {
            val matchingUploaded = if (category == PhotoCategory.ALL) {
                uploaded
            } else {
                uploaded.filter { it.category == category }
            }
            val catalogBase = if (category == PhotoCategory.ALL) {
                PhotoCatalog.homeFeed
            } else {
                PhotoCatalog.items.filter { it.category == category }
            }
            val base = matchingUploaded + catalogBase
            val cleanQuery = query.trim().lowercase()
            if (cleanQuery.isEmpty()) return base
            return base.filter { photo ->
                photo.title.lowercase().contains(cleanQuery) ||
                    photo.author.lowercase().contains(cleanQuery) ||
                    photo.category.id.contains(cleanQuery) ||
                    photo.tags.any { it.lowercase().contains(cleanQuery) }
            }
        }
    }
}
