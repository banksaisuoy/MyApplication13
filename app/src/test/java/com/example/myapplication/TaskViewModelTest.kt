package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TaskViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadTasks initial state is Loading`() = runTest {
        val viewModel = TaskViewModel(MockRepository(emptyList(), 0))
        val initialState = viewModel.uiState.first()
        assertTrue("Initial state should be loading", initialState is TaskUiState.Loading)
    }

    @Test
    fun `loadTasks returns Success when repository returns tasks`() = runTest {
        val mockTasks = listOf(
            Task("1", "Test", "Test Desc", TaskStatus.TODO)
        )
        val viewModel = TaskViewModel(MockRepository(mockTasks, 100))

        // Let the coroutine finish its job
        advanceUntilIdle()

        val currentState = viewModel.uiState.value
        assertTrue("State should be Success", currentState is TaskUiState.Success)
        assertEquals(mockTasks, (currentState as TaskUiState.Success).tasks)
    }

    @Test
    fun `loadTasks returns Empty when repository returns empty list`() = runTest {
        val viewModel = TaskViewModel(MockRepository(emptyList(), 100))

        advanceUntilIdle()

        val currentState = viewModel.uiState.value
        assertTrue("State should be Empty", currentState is TaskUiState.Empty)
    }

    @Test
    fun `loadTasks returns Error when repository throws exception`() = runTest {
        val viewModel = TaskViewModel(ErrorRepository())

        advanceUntilIdle()

        val currentState = viewModel.uiState.value
        assertTrue("State should be Error", currentState is TaskUiState.Error)
        assertEquals("Test Error", (currentState as TaskUiState.Error).message)
    }
}

class MockRepository(private val tasksToReturn: List<Task>, private val delayMs: Long) : TaskRepository() {
    override suspend fun getTasks(): List<Task> {
        delay(delayMs)
        return tasksToReturn
    }
}

class ErrorRepository : TaskRepository() {
    override suspend fun getTasks(): List<Task> {
        throw Exception("Test Error")
    }
}
