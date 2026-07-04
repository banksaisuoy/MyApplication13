package com.example.myapplication

import kotlinx.coroutines.delay

class GalleryRepository {
    suspend fun fetchItems(): List<GalleryItem> {
        // Simulate network delay
        delay(1500)
        return listOf(
            GalleryItem("1", "Majestic Mountain", "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=500&q=80"),
            GalleryItem("2", "Forest Stream", "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?auto=format&fit=crop&w=500&q=80"),
            GalleryItem("3", "Ocean View", "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=500&q=80"),
            GalleryItem("4", "City Lights", "https://images.unsplash.com/photo-1477959858617-6c0843f4439d?auto=format&fit=crop&w=500&q=80"),
            GalleryItem("5", "Desert Dunes", "https://images.unsplash.com/photo-1473580044384-7ba9967e16a0?auto=format&fit=crop&w=500&q=80"),
            GalleryItem("6", "Snowy Peaks", "https://images.unsplash.com/photo-1454496522488-7a8e488e8606?auto=format&fit=crop&w=500&q=80"),
            GalleryItem("7", "Autumn Leaves", "https://images.unsplash.com/photo-1444464666168-49b626d855cb?auto=format&fit=crop&w=500&q=80"),
            GalleryItem("8", "Starry Night", "https://images.unsplash.com/photo-1419242902214-272b3f66ee7a?auto=format&fit=crop&w=500&q=80"),
            GalleryItem("9", "Tropical Beach", "https://images.unsplash.com/photo-1506929562872-bb421503ef21?auto=format&fit=crop&w=500&q=80"),
            GalleryItem("10", "Ancient Ruins", "https://images.unsplash.com/photo-1504150558240-0b4fd8946624?auto=format&fit=crop&w=500&q=80")
        )
    }
}
