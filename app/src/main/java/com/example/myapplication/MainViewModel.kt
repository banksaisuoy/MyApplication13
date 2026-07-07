package com.example.myapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _uiState = MutableLiveData<String>("Hello World!")
    val uiState: LiveData<String> = _uiState

    fun loadMockData() {
        viewModelScope.launch {
            _uiState.value = "Loading..."
            delay(1000) // Simulate network delay
            _uiState.value = "Hello from MVVM Mock Data!"
        }
    }
}
