package com.example.jomsharemakan.model

data class FoodItem(
    val id: String = "",
    val title: String = "",
    val category: String = "Bakery",
    val quantity: Int = 1,
    val unit: String = "packs",
    val pickupLocation: String = "",
    val pickupDeadline: Long = 0L,
    val description: String = "",
    val imageData: String = "", // Compressed image path or Base64 string
    val status: String = STATUS_AVAILABLE, // AVAILABLE, RESERVED, COLLECTED, CANCELLED
    val donorName: String = "",
    val reservedBy: String = "",
    val createdAt: Long = System.currentTimeMillis()
) {
    companion object {
        const val STATUS_AVAILABLE = "AVAILABLE"
        const val STATUS_RESERVED = "RESERVED"
        const val STATUS_COLLECTED = "COLLECTED"
        const val STATUS_CANCELLED = "CANCELLED"
    }
}