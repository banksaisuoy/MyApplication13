package com.example.myapplication

import android.content.Context
import android.content.SharedPreferences

interface SettingsRepository {
    fun isDarkModeEnabled(): Boolean
    fun setDarkModeEnabled(enabled: Boolean)
}

class MockLocalSettingsRepository(context: Context) : SettingsRepository {

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("app_settings_prefs", Context.MODE_PRIVATE)

    companion object {
        const val KEY_DARK_MODE = "key_dark_mode"
    }

    override fun isDarkModeEnabled(): Boolean {
        // Default to false (light mode)
        return sharedPreferences.getBoolean(KEY_DARK_MODE, false)
    }

    override fun setDarkModeEnabled(enabled: Boolean) {
        sharedPreferences.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
    }
}
