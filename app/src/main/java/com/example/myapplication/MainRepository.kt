package com.example.myapplication

import kotlinx.coroutines.delay

class MainRepository {
    suspend fun fetchGreeting(): String {
        // Simulate network delay
        delay(500)
        return "Hello from Repository!"
    }
}
