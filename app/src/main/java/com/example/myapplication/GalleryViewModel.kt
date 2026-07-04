package com.example.myapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class GalleryViewModel(private val repository: GalleryRepository = GalleryRepository()) : ViewModel() {

    private val _items = MutableLiveData<List<GalleryItem>>()
    val items: LiveData<List<GalleryItem>> = _items

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    init {
        loadItems()
    }

    fun loadItems() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val fetchedItems = repository.fetchItems()
                _items.value = fetchedItems
            } catch (e: Exception) {
                // Handle error if needed (though our mock repo doesn't throw)
                _items.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }
}
