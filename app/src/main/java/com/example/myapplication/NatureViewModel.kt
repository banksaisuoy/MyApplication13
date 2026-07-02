package com.example.myapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class NatureViewModel : ViewModel() {
    private val repository = NatureRepository()

    private val _natureItems = MutableLiveData<List<NatureItem>>()
    val natureItems: LiveData<List<NatureItem>> = _natureItems

    init {
        loadNatureItems()
    }

    private fun loadNatureItems() {
        val items = repository.getNatureItems()
        _natureItems.value = items
    }
}
