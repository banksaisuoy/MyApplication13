package com.example.myapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _uiState = MutableLiveData<UiState>()
    val uiState: LiveData<UiState> = _uiState

    init {
        loadUsers()
    }

    fun loadUsers() {
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            delay(1000) // Simulate network delay
            val mockUsers = listOf(
                User(1, "Alice Smith", "alice@example.com", "https://i.pravatar.cc/150?u=1"),
                User(2, "Bob Jones", "bob@example.com", "https://i.pravatar.cc/150?u=2"),
                User(3, "Charlie Brown", "charlie@example.com", "https://i.pravatar.cc/150?u=3"),
                User(4, "Diana Prince", "diana@example.com", "https://i.pravatar.cc/150?u=4"),
                User(5, "Eve Davis", "eve@example.com", "https://i.pravatar.cc/150?u=5")
            )
            _uiState.value = UiState.Success(mockUsers)
        }
    }

    sealed class UiState {
        object Loading : UiState()
        data class Success(val users: List<User>) : UiState()
        data class Error(val message: String) : UiState()
    }
}
