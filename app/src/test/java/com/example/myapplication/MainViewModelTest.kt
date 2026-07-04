package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class MainViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @Test
    fun `initial counter value is 0`() {
        val viewModel = MainViewModel()
        assertEquals(0, viewModel.counter.value)
    }

    @Test
    fun `increment increases counter by 1`() {
        val viewModel = MainViewModel()
        viewModel.increment()
        assertEquals(1, viewModel.counter.value)

        viewModel.increment()
        assertEquals(2, viewModel.counter.value)
    }
}
