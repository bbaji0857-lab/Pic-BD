package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PicBdDao {

    @Query("SELECT * FROM favorite_photos ORDER BY savedAt DESC")
    fun getAllFavorites(): Flow<List<FavoritePhotoEntity>>

    @Query("SELECT photoId FROM favorite_photos")
    fun getFavoriteIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoritePhotoEntity)

    @Query("DELETE FROM favorite_photos WHERE photoId = :photoId")
    suspend fun deleteFavoriteById(photoId: String)

    @Query("DELETE FROM favorite_photos")
    suspend fun clearAllFavorites()

    @Query("SELECT * FROM download_history ORDER BY downloadedAt DESC")
    fun getDownloadHistory(): Flow<List<DownloadRecordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDownload(record: DownloadRecordEntity)

    @Query("DELETE FROM download_history")
    suspend fun clearDownloadHistory()

    @Query("SELECT * FROM uploaded_photos ORDER BY createdAt DESC")
    fun getAllUploadedPhotos(): Flow<List<UploadedPhotoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUploadedPhoto(photo: UploadedPhotoEntity)

    @Query("DELETE FROM uploaded_photos WHERE photoId = :photoId")
    suspend fun deleteUploadedPhotoById(photoId: String)
}
