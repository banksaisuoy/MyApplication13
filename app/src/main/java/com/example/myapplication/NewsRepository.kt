package com.example.myapplication

import java.util.UUID

class NewsRepository {

    fun getMockNewsArticles(): List<NewsArticle> {
        val articles = mutableListOf<NewsArticle>()
        for (i in 1..20) {
            articles.add(
                NewsArticle(
                    id = UUID.randomUUID().toString(),
                    title = "Exciting Tech Innovation #$i: Shaping the Future",
                    description = "A detailed look into how the latest advancements in technology are changing our daily lives. This article covers the impact of AI, quantum computing, and more.",
                    imageUrl = "https://picsum.photos/seed/${UUID.randomUUID()}/400/200",
                    author = "Author Name $i",
                    publishedAt = "2 hours ago"
                )
            )
        }
        return articles
    }
}
