package com.example.pantrypal

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.pantrypal.viewmodel.GroceryViewModel
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.pantrypal.data.DatabaseProvider
import com.example.pantrypal.repository.GroceryRepository
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pantrypal.ui.screens.HomeScreen
import com.example.pantrypal.ui.screens.ProfileScreen
import com.example.pantrypal.viewmodel.HomeViewModel
import com.example.pantrypal.viewmodel.RecipeViewModel

@Composable
fun MainScreen(navController: NavController) {
    val context = LocalContext.current
    val homeViewModel = remember {

        val db = DatabaseProvider.getDatabase(context)
        val repo = GroceryRepository(db.groceryDao())

        HomeViewModel(repo)
    }

    val groceryViewModel = remember {

        val db = DatabaseProvider.getDatabase(context)

        val repo = GroceryRepository(db.groceryDao())

        GroceryViewModel(repo)
    }
    val recipeViewModel = remember {

        val db = DatabaseProvider.getDatabase(context)
        val repo = GroceryRepository(db.groceryDao())

        RecipeViewModel(repo)
    }

    var selectedIndex by remember { mutableStateOf(0) }

    val items = listOf(
        NavItem("home", "Home", Icons.Default.Home),
        NavItem("grocery", "Grocery", Icons.Default.ShoppingCart),
        NavItem("cook", "Cook", Icons.Default.Restaurant),
        NavItem("profile", "Profile", Icons.Default.Person)
    )

    Scaffold(

        bottomBar = {

            NavigationBar {

                items.forEachIndexed { index, item ->

                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index },
                        icon = { Icon(item.icon, item.title) },
                        label = { Text(item.title) }
                    )
                }
            }
        }

    ) { padding ->

        Box(modifier = Modifier.padding(padding)) {

            when (selectedIndex) {

                0 -> HomeScreen(navController, homeViewModel)
                1 -> GroceryScreen(groceryViewModel)
                2 -> CookScreen(recipeViewModel)
                3 -> ProfileScreen()
            }
        }
    }
}

