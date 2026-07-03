package com.example.myapplication

class Repository {
    fun fetchData(): List<DataModel> {
        return listOf(
            DataModel(1, "Item 1", "https://via.placeholder.com/150"),
            DataModel(2, "Item 2", "https://via.placeholder.com/150"),
            DataModel(3, "Item 3", "https://via.placeholder.com/150"),
            DataModel(4, "Item 4", "https://via.placeholder.com/150"),
            DataModel(5, "Item 5", "https://via.placeholder.com/150")
        )
    }
}
