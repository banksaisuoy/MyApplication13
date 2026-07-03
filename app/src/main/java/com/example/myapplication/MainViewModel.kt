package com.example.myapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    private val repository = NatureRepository()

    private val _natureItems = MutableLiveData<List<NatureItem>>()
    val natureItems: LiveData<List<NatureItem>> = _natureItems

    init {
        loadData()
    }

    private fun loadData() {
        _natureItems.value = repository.getNatureItems()
    }
}