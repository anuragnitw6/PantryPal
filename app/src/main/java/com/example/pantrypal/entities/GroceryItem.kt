package com.example.pantrypal.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "grocery")
data class GroceryItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,

    val quantity: Float,

    val unit: String,   // kg, pcs, litre

    val expiryDate: Long?,
    val lowStockThreshold: Float = 1f
)