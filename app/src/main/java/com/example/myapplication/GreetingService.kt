package com.example.myapplication

object GreetingService {
    fun generateGreeting(name: String?): String {
        return if (name.isNullOrBlank()) {
            "Hello, World!"
        } else {
            "Hello, $name!"
        }
    }
}
