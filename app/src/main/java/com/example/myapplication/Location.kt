package com.example.myapplication

data class Location(
    val id: Int,
    val name: String,
    val description: String,
    val imageUrl: String
)

object LocationRepository {
    fun getLocations(): List<Location> {
        return listOf(
            Location(
                id = 1,
                name = "Mount Fuji, Japan",
                description = "Japan's Mt. Fuji is an active volcano about 100 kilometers southwest of Tokyo.",
                imageUrl = "https://images.unsplash.com/photo-1490806843957-31f4c9a91c65?ixlib=rb-4.0.3&auto=format&fit=crop&w=1000&q=80"
            ),
            Location(
                id = 2,
                name = "Santorini, Greece",
                description = "Santorini is one of the Cyclades islands in the Aegean Sea. It was devastated by a volcanic eruption in the 16th century BC.",
                imageUrl = "https://images.unsplash.com/photo-1613395877344-13d4a8e0d49e?ixlib=rb-4.0.3&auto=format&fit=crop&w=1000&q=80"
            ),
            Location(
                id = 3,
                name = "Banff National Park, Canada",
                description = "Banff National Park is Canada's oldest national park, established in 1885 in the Rocky Mountains.",
                imageUrl = "https://images.unsplash.com/photo-1573516597258-294715560b29?ixlib=rb-4.0.3&auto=format&fit=crop&w=1000&q=80"
            ),
            Location(
                id = 4,
                name = "Swiss Alps, Switzerland",
                description = "The Alpine region of Switzerland, conventionally referred to as the Swiss Alps, represents a major natural feature of the country.",
                imageUrl = "https://images.unsplash.com/photo-1530122037265-a5f1f91d3b99?ixlib=rb-4.0.3&auto=format&fit=crop&w=1000&q=80"
            ),
            Location(
                id = 5,
                name = "Machu Picchu, Peru",
                description = "Machu Picchu is an Incan citadel set high in the Andes Mountains in Peru, above the Urubamba River valley.",
                imageUrl = "https://images.unsplash.com/photo-1587595431973-160d0d94add1?ixlib=rb-4.0.3&auto=format&fit=crop&w=1000&q=80"
            ),
            Location(
                id = 6,
                name = "Plitvice Lakes, Croatia",
                description = "Plitvice Lakes National Park is a 295-sq.-km forest reserve in central Croatia. It's known for a chain of 16 terraced lakes.",
                imageUrl = "https://images.unsplash.com/photo-1600257523924-a5a415ff6a42?ixlib=rb-4.0.3&auto=format&fit=crop&w=1000&q=80"
            )
        )
    }
}
