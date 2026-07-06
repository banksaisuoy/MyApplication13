package com.example.myapplication

import android.content.Context
import android.content.SharedPreferences
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.Mockito.verify
import org.mockito.MockitoAnnotations
import org.mockito.ArgumentMatchers.anyBoolean
import org.mockito.ArgumentMatchers.anyString
import org.mockito.ArgumentMatchers.eq

class SettingsRepositoryTest {

    @Mock
    private lateinit var mockContext: Context

    @Mock
    private lateinit var mockSharedPreferences: SharedPreferences

    @Mock
    private lateinit var mockEditor: SharedPreferences.Editor

    private lateinit var repository: MockLocalSettingsRepository

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)

        `when`(mockContext.getSharedPreferences("app_settings_prefs", Context.MODE_PRIVATE))
            .thenReturn(mockSharedPreferences)

        `when`(mockSharedPreferences.edit()).thenReturn(mockEditor)
        `when`(mockEditor.putBoolean(anyString(), anyBoolean())).thenReturn(mockEditor)

        repository = MockLocalSettingsRepository(mockContext)
    }

    @Test
    fun isDarkModeEnabled_returnsDefaultFalse_whenNotSet() {
        `when`(mockSharedPreferences.getBoolean(MockLocalSettingsRepository.KEY_DARK_MODE, false))
            .thenReturn(false)

        val result = repository.isDarkModeEnabled()

        assertFalse(result)
        verify(mockSharedPreferences).getBoolean(MockLocalSettingsRepository.KEY_DARK_MODE, false)
    }

    @Test
    fun isDarkModeEnabled_returnsTrue_whenSetToTrue() {
        `when`(mockSharedPreferences.getBoolean(MockLocalSettingsRepository.KEY_DARK_MODE, false))
            .thenReturn(true)

        val result = repository.isDarkModeEnabled()

        assertTrue(result)
        verify(mockSharedPreferences).getBoolean(MockLocalSettingsRepository.KEY_DARK_MODE, false)
    }

    @Test
    fun setDarkModeEnabled_savesValueToSharedPreferences() {
        repository.setDarkModeEnabled(true)

        verify(mockEditor).putBoolean(MockLocalSettingsRepository.KEY_DARK_MODE, true)
        verify(mockEditor).apply()
    }
}
