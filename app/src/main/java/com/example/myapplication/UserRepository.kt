package com.example.myapplication

class UserRepository {
    fun getUser(): User {
        return User(
            id = 1,
            name = "Test User",
            avatarUrl = "https://example.com/avatar.png"
        )
    }
}
