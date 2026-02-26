package com.example.pantrypal.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pantrypal.data.Recipe
import com.example.pantrypal.data.RecipeData
import com.example.pantrypal.data.matchRecipes
import com.example.pantrypal.repository.GroceryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
class RecipeViewModel(
    private val repository: GroceryRepository
) : ViewModel() {

    private val _recipes =
        MutableStateFlow<List<Recipe>>(emptyList())

    val recipes: StateFlow<List<Recipe>> = _recipes

    fun loadRecipes() {

        viewModelScope.launch {

            repository.getIngredientNames()
                .collect { ingredients ->

                    _recipes.value =
                        matchRecipes(
                            ingredients,
                            RecipeData.recipes
                        )
                }
        }
    }
}