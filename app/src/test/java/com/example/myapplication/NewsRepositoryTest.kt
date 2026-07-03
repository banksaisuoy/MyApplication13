package com.example.myapplication

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class NewsRepositoryTest {

    private val repository = NewsRepository()

    @Test
    fun getMockNewsArticles_returnsList() {
        val articles = repository.getMockNewsArticles()

        assertNotNull(articles)
        assertEquals(20, articles.size)

        val firstArticle = articles[0]
        assertNotNull(firstArticle.id)
        assertNotNull(firstArticle.title)
        assertNotNull(firstArticle.description)
        assertNotNull(firstArticle.imageUrl)
        assertNotNull(firstArticle.author)
        assertNotNull(firstArticle.publishedAt)
    }
}
