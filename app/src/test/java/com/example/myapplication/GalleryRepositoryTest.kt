package com.example.myapplication

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GalleryRepositoryTest {

    private lateinit var repository: GalleryRepository

    @Before
    fun setup() {
        repository = GalleryRepository()
    }

    @Test
    fun testFetchItemsReturnsMockData() = runTest {
        val items = repository.fetchItems()
        assertEquals(10, items.size)
        assertTrue(items.any { it.title == "Majestic Mountain" })
    }
}
