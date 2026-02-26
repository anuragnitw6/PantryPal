package com.example.pantrypal.data

object RecipeData {

    val recipes = listOf(

        Recipe(
            name = "Paneer Butter Masala",
            ingredients = listOf("paneer", "butter", "tomato", "cream", "spices"),
            timeMinutes = 30,
            difficulty = "Medium"
        ),

        Recipe(
            name = "Masala Omelette",
            ingredients = listOf("egg", "onion", "tomato", "chilli"),
            timeMinutes = 10,
            difficulty = "Easy"
        ),

        Recipe(
            name = "Veg Fried Rice",
            ingredients = listOf("rice", "carrot", "beans", "onion", "soy sauce"),
            timeMinutes = 20,
            difficulty = "Easy"
        ),

        Recipe(
            name = "Dal Tadka",
            ingredients = listOf("dal", "garlic", "onion", "ghee", "spices"),
            timeMinutes = 25,
            difficulty = "Easy"
        ),

        Recipe(
            name = "Aloo Paratha",
            ingredients = listOf("potato", "wheat flour", "butter", "spices"),
            timeMinutes = 35,
            difficulty = "Medium"
        )
    )
}