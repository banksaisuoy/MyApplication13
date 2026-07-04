package com.example.myapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MainViewModel(private val repository: MainRepository = MainRepository()) : ViewModel() {

    private val _greetingText = MutableLiveData<String>()
    val greetingText: LiveData<String> = _greetingText

    init {
        loadGreeting()
    }

    fun loadGreeting() {
        viewModelScope.launch {
            val result = repository.fetchGreeting()
            _greetingText.value = result
        }
    }
}
