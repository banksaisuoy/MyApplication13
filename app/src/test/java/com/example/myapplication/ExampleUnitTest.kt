package com.example.myapplication

import org.junit.Test
import org.junit.Assert.*
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import org.junit.Rule

class ExampleUnitTest {

    @get:Rule
    val rule = InstantTaskExecutorRule()

    @Test
    fun repository_returnsMockData() {
        val repository = Repository()
        val data = repository.fetchData()
        assertTrue(data.isNotEmpty())
        assertEquals(5, data.size)
    }

    @Test
    fun mainViewModel_loadsData() {
        val viewModel = MainViewModel()
        viewModel.data.observeForever { }
        val data = viewModel.data.value
        assertNotNull(data)
        assertTrue(data!!.isNotEmpty())
    }
}