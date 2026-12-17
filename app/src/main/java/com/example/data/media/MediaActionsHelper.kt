package com.example.data.media

import android.app.WallpaperManager
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.media.MediaScannerConnection
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.core.content.FileProvider
import com.example.data.model.PhotoItem
import com.example.data.model.WallpaperTarget
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

class MediaActionsHelper(
    private val context: Context,
    private val okHttpClient: OkHttpClient
) {

    suspend fun downloadToGallery(
        photo: PhotoItem,
        highQuality: Boolean
    ): Result<Uri> = withContext(Dispatchers.IO) {
        runCatching {
            val bytes = readPhotoBytes(photo, highQuality)
            val fileName = "PicBD_${photo.id}_${System.currentTimeMillis()}.jpg"

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                val contentValues = ContentValues().apply {
                    put(MediaStore.Images.Media.DISPLAY_NAME, fileName)
                    put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
                    put(
                        MediaStore.Images.Media.RELATIVE_PATH,
                        "${Environment.DIRECTORY_PICTURES}/Pic BD"
                    )
                    put(MediaStore.Images.Media.IS_PENDING, 1)
                }

                val uri = resolver.insert(
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                    contentValues
                ) ?: throw IOException("Failed to create MediaStore record")

                try {
                    resolver.openOutputStream(uri)?.use { stream ->
                        stream.write(bytes)
                        stream.flush()
                    } ?: throw IOException("Failed to open output stream")

                    contentValues.clear()
                    contentValues.put(MediaStore.Images.Media.IS_PENDING, 0)
                    resolver.update(uri, contentValues, null, null)
                    uri
                } catch (e: Exception) {
                    resolver.delete(uri, null, null)
                    throw e
                }
            } else {
                @Suppress("DEPRECATION")
                val picturesDir = Environment.getExternalStoragePublicDirectory(
                    Environment.DIRECTORY_PICTURES
                )
                val targetDir = File(picturesDir, "Pic BD").apply {
                    if (!exists()) mkdirs()
                }
                val destFile = File(targetDir, fileName)
                FileOutputStream(destFile).use { stream ->
                    stream.write(bytes)
                    stream.flush()
                }
                MediaScannerConnection.scanFile(
                    context,
                    arrayOf(destFile.absolutePath),
                    arrayOf("image/jpeg"),
                    null
                )
                Uri.fromFile(destFile)
            }
        }
    }

    suspend fun setAsWallpaper(
        photo: PhotoItem,
        target: WallpaperTarget
    ): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            val bytes = readPhotoBytes(photo, highQuality = true)
            val bitmap: Bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
                ?: throw IOException("Failed to decode image")

            val wallpaperManager = WallpaperManager.getInstance(context)
            val flags = when (target) {
                WallpaperTarget.HOME -> WallpaperManager.FLAG_SYSTEM
                WallpaperTarget.LOCK -> WallpaperManager.FLAG_LOCK
                WallpaperTarget.BOTH -> WallpaperManager.FLAG_SYSTEM or WallpaperManager.FLAG_LOCK
            }
            try {
                wallpaperManager.setBitmap(bitmap, null, true, flags)
            } finally {
                if (!bitmap.isRecycled) {
                    bitmap.recycle()
                }
            }
            Unit
        }
    }

    suspend fun createShareIntent(photo: PhotoItem): Result<Intent> = withContext(Dispatchers.IO) {
        runCatching {
            val bytes = readPhotoBytes(photo, highQuality = true)
            val shareDir = File(context.cacheDir, "shared_images").apply {
                if (!exists()) mkdirs()
            }
            val file = File(shareDir, "picbd_${photo.id}.jpg")
            FileOutputStream(file).use { stream ->
                stream.write(bytes)
                stream.flush()
            }
            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                file
            )
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "image/jpeg"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(
                    Intent.EXTRA_TEXT,
                    "${photo.title} • Discovered on Pic BD"
                )
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            Intent.createChooser(sendIntent, "Share photo")
        }
    }

    suspend fun savePickedImageLocally(uri: Uri): Result<Pair<String, Float>> =
        withContext(Dispatchers.IO) {
            runCatching {
                val uploadDir = File(context.filesDir, "uploaded_photos").apply {
                    if (!exists()) mkdirs()
                }
                val destFile = File(uploadDir, "admin_${System.currentTimeMillis()}.jpg")

                context.contentResolver.openInputStream(uri)?.use { input ->
                    FileOutputStream(destFile).use { output ->
                        input.copyTo(output)
                        output.flush()
                    }
                } ?: throw IOException("Could not open selected image")

                val options = BitmapFactory.Options().apply {
                    inJustDecodeBounds = true
                }
                BitmapFactory.decodeFile(destFile.absolutePath, options)
                val aspectRatio = if (options.outWidth > 0 && options.outHeight > 0) {
                    (options.outWidth.toFloat() / options.outHeight.toFloat()).coerceIn(0.55f, 1.4f)
                } else {
                    0.75f
                }

                destFile.absolutePath to aspectRatio
            }
        }

    suspend fun deleteLocalImage(filePath: String?) = withContext(Dispatchers.IO) {
        if (filePath.isNullOrBlank()) return@withContext
        runCatching {
            val file = File(filePath)
            if (file.exists()) {
                file.delete()
            }
        }
    }

    private fun readPhotoBytes(photo: PhotoItem, highQuality: Boolean): ByteArray {
        val localPath = photo.localFilePath
        if (!localPath.isNullOrBlank()) {
            val file = File(localPath)
            if (!file.exists()) {
                throw IOException("Local photo file is missing")
            }
            return file.readBytes()
        }
        return fetchImageBytes(photo.fullResolutionUrl(highQuality))
    }

    private fun fetchImageBytes(url: String): ByteArray {
        val request = Request.Builder()
            .url(url)
            .build()
        okHttpClient.newCall(request).execute().use { response ->
            if (!response.isSuccessful) {
                throw IOException("HTTP ${response.code} while fetching image")
            }
            return response.body?.bytes()
                ?: throw IOException("Empty response body")
        }
    }
}
