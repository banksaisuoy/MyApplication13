package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Rule
import org.junit.Test

class NatureViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @Test
    fun init_loadsNatureItems() {
        val viewModel = NatureViewModel()

        // Wait for LiveData to be populated (synchronous in this case, but good practice)
        val items = viewModel.natureItems.value

        assertNotNull(items)
        assertEquals(5, items?.size)
        assertEquals("Yosemite Valley", items?.get(0)?.title)
    }
}
