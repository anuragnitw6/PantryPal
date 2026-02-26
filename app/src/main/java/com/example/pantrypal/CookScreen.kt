package com.example.pantrypal

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pantrypal.viewmodel.RecipeViewModel

@Composable
fun CookScreen(viewModel: RecipeViewModel) {

    val recipes by viewModel.recipes.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadRecipes()
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        item {
            Text(
                "Recipes You Can Cook 🍳",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        items(recipes) { recipe ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {

                Column(Modifier.padding(16.dp)) {

                    Text(
                        recipe.name,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(Modifier.height(8.dp))

                    Text("⏱ ${recipe.timeMinutes} min")
                    Text("🔥 ${recipe.difficulty}")

                    Spacer(Modifier.height(8.dp))

                    Text(
                        "Ingredients: ${recipe.ingredients.joinToString()}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}