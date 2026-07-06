package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

@OptIn(ExperimentalCoroutinesApi::class)
class SettingsViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    @Mock
    private lateinit var mockRepository: SettingsRepository

    private lateinit var viewModel: SettingsViewModel

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun initialState_loadsValueFromRepository() = runTest {
        `when`(mockRepository.isDarkModeEnabled()).thenReturn(true)

        viewModel = SettingsViewModel(mockRepository)

        val isEnabled = viewModel.isDarkModeEnabled.first()
        assertTrue(isEnabled)
    }

    @Test
    fun toggleDarkMode_updatesRepositoryAndState() = runTest {
        `when`(mockRepository.isDarkModeEnabled()).thenReturn(false)
        viewModel = SettingsViewModel(mockRepository)

        // Initial state should be false
        assertFalse(viewModel.isDarkModeEnabled.first())

        // Toggle to true
        viewModel.toggleDarkMode(true)

        // Verify repository was updated
        verify(mockRepository).setDarkModeEnabled(true)

        // Verify state is updated
        assertTrue(viewModel.isDarkModeEnabled.first())
    }
}
