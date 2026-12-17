package com.example.data.model

import androidx.annotation.StringRes
import com.example.R

enum class PhotoCategory(
    val id: String,
    @param:StringRes val labelRes: Int
) {
    ALL("all", R.string.cat_all),
    NATURE("nature", R.string.cat_nature),
    BIKE("bike", R.string.cat_bike),
    CAR("car", R.string.cat_car),
    ISLAMIC("islamic", R.string.cat_islamic),
    ANIME("anime", R.string.cat_anime),
    LOVE("love", R.string.cat_love),
    DP("dp", R.string.cat_dp),
    WALLPAPER("wallpaper", R.string.cat_wallpaper);

    companion object {
        fun fromId(id: String): PhotoCategory {
            return entries.firstOrNull { it.id == id } ?: ALL
        }
    }
}

data class PhotoItem(
    val id: String,
    val title: String,
    val category: PhotoCategory,
    val unsplashPhotoId: String,
    val aspectRatio: Float,
    val author: String,
    val tags: List<String>,
    val baseDownloads: Int,
    val localFilePath: String? = null
) {
    val isLocalUpload: Boolean
        get() = !localFilePath.isNullOrBlank()

    fun thumbnailUrl(width: Int = 600): String {
        if (!localFilePath.isNullOrBlank()) {
            return "file://$localFilePath"
        }
        return "https://images.unsplash.com/$unsplashPhotoId?w=$width&q=80&auto=format&fit=crop"
    }

    fun fullResolutionUrl(highQuality: Boolean = true): String {
        if (!localFilePath.isNullOrBlank()) {
            return "file://$localFilePath"
        }
        val width = if (highQuality) 1080 else 720
        return "https://images.unsplash.com/$unsplashPhotoId?w=$width&q=80&auto=format&fit=crop"
    }

    val resolutionLabel: String
        get() {
            if (!localFilePath.isNullOrBlank()) {
                return "Local HD"
            }
            val h = (1080 / aspectRatio).toInt()
            return "1080 × $h"
        }

    companion object {
        fun imageModelUrl(unsplashPhotoId: String, localFilePath: String?, width: Int = 600): String {
            if (!localFilePath.isNullOrBlank()) {
                return "file://$localFilePath"
            }
            return "https://images.unsplash.com/$unsplashPhotoId?w=$width&q=80&auto=format&fit=crop"
        }
    }
}

enum class WallpaperTarget {
    HOME,
    LOCK,
    BOTH
}
