package com.example

import com.example.data.catalog.PhotoCatalog
import com.example.data.local.UploadedPhotoEntity
import com.example.data.model.PhotoCategory
import com.example.data.repository.PhotoRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun allCategoriesHaveAtLeastSixUniqueUnsplashPhotos() {
        val specificCategories = PhotoCategory.entries.filter { it != PhotoCategory.ALL }
        assertEquals(8, specificCategories.size)
        assertTrue(PhotoCatalog.items.size >= 49)

        specificCategories.forEach { category ->
            val matching = PhotoCatalog.items.filter { it.category == category }
            assertTrue("Expected at least 6 photos for $category", matching.size >= 6)
            matching.forEach { item ->
                val thumb = item.thumbnailUrl()
                assertTrue(thumb.startsWith("https://images.unsplash.com/photo-"))
                assertTrue(thumb.endsWith("?w=600&q=80&auto=format&fit=crop"))
                assertTrue(item.fullResolutionUrl().startsWith("https://images.unsplash.com/photo-"))
            }
        }
        val uniqueIds = PhotoCatalog.items.map { it.unsplashPhotoId }.toSet()
        assertEquals(PhotoCatalog.items.size, uniqueIds.size)
    }

    @Test
    fun homeFeedIncludesAllCatalogPhotos() {
        assertEquals(PhotoCatalog.items.size, PhotoCatalog.homeFeed.size)
    }

    @Test
    fun uploadedAdminPhotosAppearAtTopOfHomeAndCategory() {
        val adminBike = UploadedPhotoEntity(
            photoId = "admin_1001",
            title = "Custom Superbike",
            categoryId = PhotoCategory.BIKE.id,
            localFilePath = "/data/user/0/com.example/files/uploaded_photos/admin_1001.jpg",
            aspectRatio = 0.8f
        ).toPhotoItem()

        val adminNature = UploadedPhotoEntity(
            photoId = "admin_1002",
            title = "Sylhet Tea Garden",
            categoryId = PhotoCategory.NATURE.id,
            localFilePath = "/data/user/0/com.example/files/uploaded_photos/admin_1002.jpg",
            aspectRatio = 0.75f
        ).toPhotoItem()

        val uploaded = listOf(adminNature, adminBike)

        val homeFeed = PhotoRepository.filterAndCombinePhotos(
            category = PhotoCategory.ALL,
            query = "",
            uploaded = uploaded
        )
        assertEquals("admin_1002", homeFeed[0].id)
        assertEquals("admin_1001", homeFeed[1].id)
        assertTrue(homeFeed[0].thumbnailUrl().startsWith("file://"))
        assertTrue(homeFeed[0].fullResolutionUrl().startsWith("file://"))

        val bikeFeed = PhotoRepository.filterAndCombinePhotos(
            category = PhotoCategory.BIKE,
            query = "",
            uploaded = uploaded
        )
        assertEquals("admin_1001", bikeFeed.first().id)
        assertFalse(bikeFeed.any { it.id == "admin_1002" })

        val carFeed = PhotoRepository.filterAndCombinePhotos(
            category = PhotoCategory.CAR,
            query = "",
            uploaded = uploaded
        )
        assertFalse(carFeed.any { it.isLocalUpload })
    }
}
