package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.data.model.PhotoCategory
import com.example.data.model.PhotoItem

@Entity(tableName = "favorite_photos")
data class FavoritePhotoEntity(
    @PrimaryKey val photoId: String,
    val title: String,
    val categoryId: String,
    val unsplashPhotoId: String,
    val aspectRatio: Float,
    val author: String,
    val baseDownloads: Int,
    val localFilePath: String? = null,
    val savedAt: Long = System.currentTimeMillis()
) {
    fun toPhotoItem(): PhotoItem {
        val cat = PhotoCategory.fromId(categoryId)
        return PhotoItem(
            id = photoId,
            title = title,
            category = cat,
            unsplashPhotoId = unsplashPhotoId,
            aspectRatio = aspectRatio,
            author = author,
            tags = listOf(categoryId, title.lowercase()),
            baseDownloads = baseDownloads,
            localFilePath = localFilePath
        )
    }
}

@Entity(tableName = "download_history")
data class DownloadRecordEntity(
    @PrimaryKey val photoId: String,
    val title: String,
    val categoryId: String,
    val unsplashPhotoId: String,
    val aspectRatio: Float,
    val author: String,
    val localFilePath: String? = null,
    val downloadedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "uploaded_photos")
data class UploadedPhotoEntity(
    @PrimaryKey val photoId: String,
    val title: String,
    val categoryId: String,
    val localFilePath: String,
    val aspectRatio: Float,
    val author: String = "@picbd_admin",
    val createdAt: Long = System.currentTimeMillis()
) {
    fun toPhotoItem(): PhotoItem {
        val cat = PhotoCategory.fromId(categoryId)
        return PhotoItem(
            id = photoId,
            title = title,
            category = cat,
            unsplashPhotoId = "",
            aspectRatio = aspectRatio,
            author = author,
            tags = listOf(categoryId, title.lowercase(), "admin", "uploaded"),
            baseDownloads = 1,
            localFilePath = localFilePath
        )
    }
}
