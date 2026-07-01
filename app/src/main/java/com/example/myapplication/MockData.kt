package com.example.myapplication

data class ListingItem(val id: Int, val name: String, val role: String)

object MockData {
    fun getListings(): List<ListingItem> {
        return listOf(
            ListingItem(1, "Alice Smith", "Senior Developer"),
            ListingItem(2, "Bob Johnson", "Product Manager"),
            ListingItem(3, "Charlie Williams", "UX Designer"),
            ListingItem(4, "Diana Brown", "QA Engineer"),
            ListingItem(5, "Ethan Davis", "Data Scientist"),
            ListingItem(6, "Fiona Garcia", "Marketing Lead"),
            ListingItem(7, "George Martinez", "Sales Director"),
            ListingItem(8, "Hannah Rodriguez", "HR Specialist"),
            ListingItem(9, "Ian Lee", "System Administrator"),
            ListingItem(10, "Julia Perez", "Customer Support")
        )
    }
}
