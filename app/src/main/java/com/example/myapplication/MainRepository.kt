package com.example.myapplication

class MainRepository {
    suspend fun getGreeting(): String {
        return "Hello from Repository!"
    }

    suspend fun getImageUrl(): String {
        return "https://via.placeholder.com/200"
    }
}