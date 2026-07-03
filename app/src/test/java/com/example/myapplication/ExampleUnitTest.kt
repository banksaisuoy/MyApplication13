package com.example.myapplication

import org.junit.Test
import org.junit.Assert.*
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import org.junit.Rule

class ExampleUnitTest {
    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @Test
    fun testUserRepository() {
        val repository = UserRepository()
        val user = repository.getUser()
        assertEquals(1, user.id)
        assertEquals("Test User", user.name)
        assertEquals("https://example.com/avatar.png", user.avatarUrl)
    }

    @Test
    fun testMainViewModel() {
        val repository = UserRepository()
        val viewModel = MainViewModel(repository)
        viewModel.loadUser()

        val user = viewModel.user.value
        assertNotNull(user)
        assertEquals(1, user?.id)
        assertEquals("Test User", user?.name)
    }
}
