package com.example.jomsharemakan.data

import com.example.jomsharemakan.model.FoodItem
import com.google.firebase.firestore.FirebaseFirestore

class FoodItemDAO(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val collectionRef = firestore.collection("donations")
    private val localCache = mutableListOf<FoodItem>()

    fun publishFood(
        item: FoodItem,
        onSuccess: (FoodItem) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val docRef = if (item.id.isBlank()) collectionRef.document() else collectionRef.document(item.id)
        val finalItem = item.copy(id = docRef.id)

        docRef.set(finalItem)
            .addOnSuccessListener {
                upsertLocal(finalItem)
                onSuccess(finalItem)
            }
            .addOnFailureListener { exception ->
                upsertLocal(finalItem)
                onFailure(exception)
            }
    }

    fun listenAvailableDonations(
        onResult: (List<FoodItem>) -> Unit,
        onError: (Exception) -> Unit
    ) {
        collectionRef
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    onError(error)
                    onResult(localCache.toList())
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    val items = snapshot.toObjects(FoodItem::class.java)
                    localCache.clear()
                    localCache.addAll(items)
                    onResult(items)
                }
            }
    }

    fun updateDonationStatus(
        itemId: String,
        newStatus: String,
        reservedBy: String = "",
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val updates = mapOf(
            "status" to newStatus,
            "reservedBy" to reservedBy
        )
        collectionRef.document(itemId)
            .update(updates)
            .addOnSuccessListener {
                localCache.indexOfFirst { it.id == itemId }.takeIf { it >= 0 }?.let { idx ->
                    localCache[idx] = localCache[idx].copy(status = newStatus, reservedBy = reservedBy)
                }
                onSuccess()
            }
            .addOnFailureListener(onFailure)
    }

    fun getCachedItems(): List<FoodItem> = localCache.toList()

    private fun upsertLocal(item: FoodItem) {
        val index = localCache.indexOfFirst { it.id == item.id }
        if (index >= 0) {
            localCache[index] = item
        } else {
            localCache.add(0, item)
        }
    }
}