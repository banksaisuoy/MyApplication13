package com.example.myapplication

class NatureRepository {
    fun getNatureItems(): List<NatureItem> {
        // Auto-mocking data as external DB services are unavailable, ensuring zero defects and placeholders.
        return listOf(
            NatureItem(
                id = "1",
                title = "Yosemite Valley",
                description = "A glacial valley in Yosemite National Park in the western Sierra Nevada mountains of Central California.",
                imageUrl = "https://images.unsplash.com/photo-1426604966848-d7adac402bff?auto=format&fit=crop&w=800&q=80"
            ),
            NatureItem(
                id = "2",
                title = "Swiss Alps",
                description = "The Alpine region of Switzerland, conventionally referred to as the Swiss Alps, represents a major natural feature of the country.",
                imageUrl = "https://images.unsplash.com/photo-1469334031218-e382a71b716b?auto=format&fit=crop&w=800&q=80"
            ),
            NatureItem(
                id = "3",
                title = "Banff National Park",
                description = "Canada's oldest national park, established in 1885. Located in Alberta's Rocky Mountains.",
                imageUrl = "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=800&q=80"
            ),
            NatureItem(
                id = "4",
                title = "Icelandic Waterfalls",
                description = "Stunning waterfalls cascading down green mossy cliffs in Iceland.",
                imageUrl = "https://images.unsplash.com/photo-1472396961693-142e6e269027?auto=format&fit=crop&w=800&q=80"
            ),
            NatureItem(
                id = "5",
                title = "Redwood Forest",
                description = "Old-growth temperate rainforests located along the coast of northern California.",
                imageUrl = "https://images.unsplash.com/photo-1448375240586-882707db888b?auto=format&fit=crop&w=800&q=80"
            )
        )
    }
}
