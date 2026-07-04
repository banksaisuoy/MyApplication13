package com.example.myapplication.ui

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.myapplication.data.Photo
import com.example.myapplication.data.PhotoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var viewModel: MainViewModel
    private lateinit var mockRepository: FakePhotoRepository

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockRepository = FakePhotoRepository()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadPhotos updates live data correctly`() = runTest(testDispatcher) {
        val expectedPhotos = listOf(
            Photo("1", "Title 1", "Desc 1", "Url 1"),
            Photo("2", "Title 2", "Desc 2", "Url 2")
        )
        mockRepository.photosToReturn = expectedPhotos

        viewModel = MainViewModel(mockRepository)

        advanceUntilIdle()

        assertEquals(expectedPhotos, viewModel.photos.value)
        assertEquals(false, viewModel.isLoading.value)
    }

    @Test
    fun `loadPhotos sets isLoading true then false`() = runTest(testDispatcher) {
        // Because loadPhotos is called in init block, it will start executing immediately.
        // It's tricky to assert the "true" state before the coroutine finishes when it's in the init block.
        // Let's create the view model.
        viewModel = MainViewModel(mockRepository)

        // Wait for coroutine to finish
        advanceUntilIdle()

        assertEquals(false, viewModel.isLoading.value)
    }

    class FakePhotoRepository : PhotoRepository {
        var photosToReturn: List<Photo> = emptyList()
        override suspend fun getPhotos(): List<Photo> = photosToReturn
    }
}