package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.Observer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.verify
import org.mockito.MockitoAnnotations

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var viewModel: MainViewModel

    @Mock
    private lateinit var observer: Observer<MainViewModel.UiState>

    private lateinit var autoCloseable: AutoCloseable

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        autoCloseable = MockitoAnnotations.openMocks(this)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        autoCloseable.close()
    }

    @Test
    fun `loadUsers emits Loading then Success state`() = runTest {
        // We delay the initialization to observe the first emission
        viewModel = MainViewModel()
        viewModel.uiState.observeForever(observer)

        // When ViewModel is initialized, loadUsers is called automatically

        // Initially, the state should be Loading (or if the coroutine hasn't started, we might catch it just before)
        // With StandardTestDispatcher, the coroutine is queued but not executed until we advance the dispatcher

        assertTrue(viewModel.uiState.value is MainViewModel.UiState.Loading)

        // Advance time to allow the coroutine delay(1000) to complete
        testDispatcher.scheduler.advanceTimeBy(1000)
        testDispatcher.scheduler.runCurrent()

        val value = viewModel.uiState.value
        assertTrue(value is MainViewModel.UiState.Success)

        val successState = value as MainViewModel.UiState.Success
        assertEquals(5, successState.users.size)
        assertEquals("Alice Smith", successState.users[0].name)

        viewModel.uiState.removeObserver(observer)
    }

    @Test
    fun `manual loadUsers call resets state to Loading then Success`() = runTest {
        viewModel = MainViewModel()

        // Advance time to finish the initial load
        testDispatcher.scheduler.advanceUntilIdle()

        assertTrue(viewModel.uiState.value is MainViewModel.UiState.Success)

        // Call loadUsers manually
        viewModel.loadUsers()

        // Should immediately go back to Loading
        assertTrue(viewModel.uiState.value is MainViewModel.UiState.Loading)

        // Advance time again
        testDispatcher.scheduler.advanceUntilIdle()

        // Should be back to Success
        assertTrue(viewModel.uiState.value is MainViewModel.UiState.Success)
    }

    @Test
    fun `Error state exists for coverage`() {
        // Just for 100% coverage since we sealed the class but didn't use Error yet.
        val errorState = MainViewModel.UiState.Error("Test error")
        assertEquals("Test error", errorState.message)
    }
}