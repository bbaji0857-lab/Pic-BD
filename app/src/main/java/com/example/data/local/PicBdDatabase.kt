package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        FavoritePhotoEntity::class,
        DownloadRecordEntity::class,
        UploadedPhotoEntity::class
    ],
    version = 4,
    exportSchema = false
)
abstract class PicBdDatabase : RoomDatabase() {
    abstract fun picBdDao(): PicBdDao

    companion object {
        @Volatile
        private var INSTANCE: PicBdDatabase? = null

        private val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE favorite_photos ADD COLUMN localFilePath TEXT")
                db.execSQL("ALTER TABLE download_history ADD COLUMN localFilePath TEXT")
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS uploaded_photos (
                        photoId TEXT NOT NULL PRIMARY KEY,
                        title TEXT NOT NULL,
                        categoryId TEXT NOT NULL,
                        localFilePath TEXT NOT NULL,
                        aspectRatio REAL NOT NULL,
                        author TEXT NOT NULL,
                        createdAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        fun getInstance(context: Context): PicBdDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PicBdDatabase::class.java,
                    "pic_bd_database"
                )
                    .addMigrations(MIGRATION_3_4)
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
