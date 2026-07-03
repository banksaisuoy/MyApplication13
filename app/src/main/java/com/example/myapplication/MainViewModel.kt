package com.example.myapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel(private val repository: Repository = Repository()) : ViewModel() {

    private val _data = MutableLiveData<List<DataModel>>()
    val data: LiveData<List<DataModel>> = _data

    init {
        loadData()
    }

    private fun loadData() {
        _data.value = repository.fetchData()
    }
}
