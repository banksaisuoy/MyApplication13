package com.example.myapplication

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class NatureRepositoryTest {
    @Test
    fun getNatureItems_returnsListOfItems() {
        val repository = NatureRepository()
        val items = repository.getNatureItems()

        assertNotNull(items)
        assertEquals(5, items.size)
        assertEquals("Majestic Mountains", items[0].title)
    }
}