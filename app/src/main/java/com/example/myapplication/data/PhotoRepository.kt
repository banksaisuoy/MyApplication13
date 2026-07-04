package com.example.myapplication.data

interface PhotoRepository {
    suspend fun getPhotos(): List<Photo>
}

class MockPhotoRepository : PhotoRepository {
    override suspend fun getPhotos(): List<Photo> {
        return listOf(
            Photo(
                id = "1",
                title = "Beautiful Landscape",
                description = "A stunning view of the mountains.",
                url = "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?q=80&w=1200&auto=format&fit=crop"
            ),
            Photo(
                id = "2",
                title = "City Lights",
                description = "The city shining bright at night.",
                url = "https://images.unsplash.com/photo-1477959858617-67f85cf4f1df?q=80&w=1200&auto=format&fit=crop"
            ),
            Photo(
                id = "3",
                title = "Forest Path",
                description = "A quiet walk through the deep woods.",
                url = "https://images.unsplash.com/photo-1448375240586-882707db888b?q=80&w=1200&auto=format&fit=crop"
            ),
            Photo(
                id = "4",
                title = "Ocean Waves",
                description = "Crashing waves on a rocky shore.",
                url = "https://images.unsplash.com/photo-1454496522488-7a8e488e8606?q=80&w=1200&auto=format&fit=crop"
            )
        )
    }
}