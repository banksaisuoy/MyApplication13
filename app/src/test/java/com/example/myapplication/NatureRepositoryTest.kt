package com.example.myapplication

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class NatureRepositoryTest {

    @Test
    fun getNatureItems_returnsExpectedList() {
        val repository = NatureRepository()
        val items = repository.getNatureItems()

        // Verify the list is not empty
        assertTrue(items.isNotEmpty())

        // Verify size
        assertEquals(5, items.size)

        // Verify the first item has expected properties
        val firstItem = items[0]
        assertEquals("1", firstItem.id)
        assertEquals("Yosemite Valley", firstItem.title)
        assertTrue(firstItem.imageUrl.isNotEmpty())
    }
}
