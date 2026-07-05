package com.example.myapplication

import kotlinx.coroutines.delay

open class TaskRepository {

    // Auto-mocked data
    private val mockTasks = listOf(
        Task(
            id = "1",
            title = "Fix UI bugs",
            description = "Resolve the layout issues on the dashboard and ensure it's responsive.",
            status = TaskStatus.TODO,
            imageUrl = "https://images.unsplash.com/photo-1542831371-29b0f74f9713?q=80&w=300&auto=format&fit=crop"
        ),
        Task(
            id = "2",
            title = "Optimize performance",
            description = "Reduce re-renders and improve load times by using DiffUtil.",
            status = TaskStatus.IN_PROGRESS
        ),
        Task(
            id = "3",
            title = "Write tests",
            description = "Ensure 100% test coverage for all core flows and view models.",
            status = TaskStatus.TODO
        ),
        Task(
            id = "4",
            title = "Setup CI/CD",
            description = "Configure GitHub Actions to run tests on every pull request.",
            status = TaskStatus.DONE,
            imageUrl = "https://images.unsplash.com/photo-1618401471353-b98afee0b2eb?q=80&w=300&auto=format&fit=crop"
        )
    )

    open suspend fun getTasks(): List<Task> {
        delay(800) // Simulate network delay
        return mockTasks
    }
}
