package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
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

    private lateinit var classUnderTest: MainViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        classUnderTest = MainViewModel()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state is Hello World`() {
        // Assert
        assertEquals("Hello World!", classUnderTest.uiState.value)
    }

    @Test
    fun `loadMockData updates state to loading then to Hello from MVVM Mock Data`() = runTest {
        // Use UnconfinedTestDispatcher so that the first part of the coroutine executes immediately
        Dispatchers.setMain(kotlinx.coroutines.test.UnconfinedTestDispatcher(testScheduler))
        // Re-create the class under test to pick up the new Main dispatcher
        classUnderTest = MainViewModel()

        // Act
        classUnderTest.loadMockData()

        // Before advancing, the state should be "Loading..."
        assertEquals("Loading...", classUnderTest.uiState.value)

        // Advance time to allow the coroutine delay to finish
        advanceUntilIdle()

        // Assert
        assertEquals("Hello from MVVM Mock Data!", classUnderTest.uiState.value)
    }
}
