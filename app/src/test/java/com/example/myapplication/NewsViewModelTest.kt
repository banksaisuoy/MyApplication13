package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Rule
import org.junit.Test

class NewsViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    @Test
    fun loadNews_updatesLiveData() {
        val viewModel = NewsViewModel()

        viewModel.loadNews()

        val articles = viewModel.newsArticles.value
        assertNotNull(articles)
        assertEquals(20, articles?.size)
    }
}
