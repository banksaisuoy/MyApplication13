package com.example.myapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MainViewModel(private val repository: MainRepository = MainRepository()) : ViewModel() {
    private val _greeting = MutableLiveData<String>()
    val greeting: LiveData<String> = _greeting

    private val _imageUrl = MutableLiveData<String>()
    val imageUrl: LiveData<String> = _imageUrl

    init {
        fetchData()
    }

    fun fetchData() {
        viewModelScope.launch {
            _greeting.value = repository.getGreeting()
            _imageUrl.value = repository.getImageUrl()
        }
    }
}