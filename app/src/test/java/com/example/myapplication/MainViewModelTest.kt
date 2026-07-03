package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Rule
import org.junit.Test

class MainViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @Test
    fun natureItems_areLoadedOnInit() {
        val viewModel = MainViewModel()
        val items = viewModel.natureItems.value

        assertNotNull(items)
        assertEquals(5, items?.size)
    }
}