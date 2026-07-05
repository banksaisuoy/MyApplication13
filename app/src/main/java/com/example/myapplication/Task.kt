package com.example.myapplication

data class Task(
    val id: String,
    val title: String,
    val description: String,
    val status: TaskStatus,
    val imageUrl: String? = null
)

enum class TaskStatus {
    TODO, IN_PROGRESS, DONE
}
