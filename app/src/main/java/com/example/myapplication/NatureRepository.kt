package com.example.myapplication

class NatureRepository {
    fun getNatureItems(): List<NatureItem> {
        return listOf(
            NatureItem(
                id = 1,
                title = "Majestic Mountains",
                description = "Experience the breathtaking view of snow-capped peaks.",
                imageUrl = "https://picsum.photos/id/1018/800/600"
            ),
            NatureItem(
                id = 2,
                title = "Serene Forest",
                description = "A peaceful walk through ancient woods.",
                imageUrl = "https://picsum.photos/id/1015/800/600"
            ),
            NatureItem(
                id = 3,
                title = "Ocean Waves",
                description = "Feel the calm of the vast ocean and its gentle waves.",
                imageUrl = "https://picsum.photos/id/1043/800/600"
            ),
            NatureItem(
                id = 4,
                title = "Desert Dunes",
                description = "Golden sands stretching as far as the eye can see.",
                imageUrl = "https://picsum.photos/id/237/800/600"
            ),
            NatureItem(
                id = 5,
                title = "Northern Lights",
                description = "A spectacular light show in the night sky.",
                imageUrl = "https://picsum.photos/id/1000/800/600"
            )
        )
    }
}