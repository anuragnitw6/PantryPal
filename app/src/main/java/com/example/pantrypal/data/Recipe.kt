package com.example.pantrypal.data

data class Recipe(
    val name: String,
    val ingredients: List<String>,
    val timeMinutes: Int,
    val difficulty: String
)