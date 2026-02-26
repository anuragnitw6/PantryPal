package com.example.pantrypal.data


fun matchRecipes(
    userIngredients: List<String>,
    recipes: List<Recipe>
): List<Recipe> {

    return recipes.sortedByDescending { recipe ->

        recipe.ingredients.count { ingredient ->
            userIngredients.any {
                it.contains(ingredient, ignoreCase = true)
            }
        }
    }
}