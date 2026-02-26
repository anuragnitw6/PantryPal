package com.example.pantrypal.domain.matcher

import com.example.pantrypal.data.RecipeEntity

object IngredientMatcher {

    fun matchRecipes(
        userIngredients: List<String>,
        recipes: List<RecipeEntity>
    ): List<RecipeEntity> {

        return recipes.sortedByDescending { recipe ->

            val recipeIngredients =
                recipe.ingredients.split(",")

            recipeIngredients.count {
                userIngredients.contains(it.trim())
            }
        }
    }
}
