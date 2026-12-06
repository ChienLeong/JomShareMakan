package com.example.jomsharemakan.filter

import com.example.jomsharemakan.model.FoodItem

class DonationFilterLogic {

    fun filterAndSort(
        items: List<FoodItem>,
        query: String = "",
        category: String = "All",
        onlyAvailable: Boolean = true
    ): List<FoodItem> {
        val normalizedQuery = query.trim().lowercase()

        return items
            .filter { item ->
                val matchesStatus = !onlyAvailable || item.status == FoodItem.STATUS_AVAILABLE
                val matchesCategory = category.equals("All", ignoreCase = true) ||
                        item.category.equals(category, ignoreCase = true)
                val matchesQuery = normalizedQuery.isEmpty() ||
                        item.title.lowercase().contains(normalizedQuery) ||
                        item.donorName.lowercase().contains(normalizedQuery) ||
                        item.pickupLocation.lowercase().contains(normalizedQuery)

                matchesStatus && matchesCategory && matchesQuery
            }
            .sortedBy { it.pickupDeadline }
    }
}