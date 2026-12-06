package com.example.jomsharemakan.validator

import com.example.jomsharemakan.model.FoodItem

class DonationValidator {

    fun validateNewDonation(
        title: String,
        quantity: Int,
        pickupLocation: String,
        pickupDeadline: Long
    ): ValidationResult {
        if (title.isBlank()) {
            return ValidationResult(false, "Food name is required.")
        }
        if (quantity <= 0) {
            return ValidationResult(false, "Quantity must be greater than 0.")
        }
        if (pickupLocation.isBlank()) {
            return ValidationResult(false, "Pickup location is required.")
        }
        if (pickupDeadline <= System.currentTimeMillis()) {
            return ValidationResult(false, "Pickup deadline must be in the future.")
        }
        return ValidationResult(true, "Valid")
    }

    fun canReserve(item: FoodItem): Boolean {
        return item.status == FoodItem.STATUS_AVAILABLE && item.quantity > 0
    }

    fun canMarkCollected(item: FoodItem): Boolean {
        return item.status == FoodItem.STATUS_RESERVED
    }

    fun canCancel(item: FoodItem): Boolean {
        return item.status == FoodItem.STATUS_AVAILABLE || item.status == FoodItem.STATUS_RESERVED
    }

    data class ValidationResult(
        val isValid: Boolean,
        val message: String
    )
}