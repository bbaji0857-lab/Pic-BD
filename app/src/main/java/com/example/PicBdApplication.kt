package com.example

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory
import coil.disk.DiskCache
import coil.memory.MemoryCache
import com.example.data.local.PicBdDatabase
import com.example.data.local.UserPreferencesRepository
import com.example.data.media.MediaActionsHelper
import com.example.data.repository.PhotoRepository
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit

class PicBdApplication : Application(), ImageLoaderFactory {

    val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(25, TimeUnit.SECONDS)
            .followRedirects(true)
            .followSslRedirects(true)
            .build()
    }

    val database: PicBdDatabase by lazy {
        PicBdDatabase.getInstance(this)
    }

    val photoRepository: PhotoRepository by lazy {
        PhotoRepository(database.picBdDao())
    }

    val preferencesRepository: UserPreferencesRepository by lazy {
        UserPreferencesRepository(this)
    }

    val mediaActionsHelper: MediaActionsHelper by lazy {
        MediaActionsHelper(this, okHttpClient)
    }

    override fun newImageLoader(): ImageLoader {
        return ImageLoader.Builder(this)
            .okHttpClient(okHttpClient)
            .memoryCache {
                MemoryCache.Builder(this)
                    .maxSizePercent(0.25)
                    .build()
            }
            .diskCache {
                DiskCache.Builder()
                    .directory(cacheDir.resolve("image_cache"))
                    .maxSizeBytes(80L * 1024L * 1024L)
                    .build()
            }
            .crossfade(200)
            .build()
    }
}
