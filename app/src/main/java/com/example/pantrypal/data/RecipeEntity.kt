package com.example.pantrypal.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,

    val ingredients: String,
    // "tomato,onion,garlic"

    val instructions: String,

    val timeMinutes: Int,

    val imageRes: String
)
