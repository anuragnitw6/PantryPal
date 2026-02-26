package com.example.pantrypal

import android.annotation.SuppressLint
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.navigation.compose.*

import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pantrypal.data.DatabaseProvider
import com.example.pantrypal.repository.GroceryRepository
import com.example.pantrypal.ui.screens.HomeScreen
import com.example.pantrypal.ui.screens.ProfileScreen
import com.example.pantrypal.ui.screens.ScanBillScreen
import com.example.pantrypal.viewmodel.GroceryViewModel
import com.example.pantrypal.viewmodel.GroceryViewModelFactory
import com.example.pantrypal.viewmodel.HomeViewModel
import com.example.pantrypal.viewmodel.RecipeViewModel

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun AppNavigation() {

    val context = LocalContext.current
    val recipeViewModel = remember {
        val db = DatabaseProvider.getDatabase(context)
        val repo = GroceryRepository(db.groceryDao())

        RecipeViewModel(repo)
    }
    val navController = rememberNavController()

    val items = listOf(
        NavItem("home", "Home", Icons.Default.Home),
        NavItem("grocery", "Grocery", Icons.Default.ShoppingCart),
        NavItem("cook", "Cook", Icons.Default.Restaurant),
        NavItem("profile", "Profile", Icons.Default.Person)
    )

    Scaffold(

        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate("scan")
                }
            ) {
                Icon(Icons.Default.CameraAlt, "Scan Bill")
            }
        },

        bottomBar = {

            NavigationBar {

                val currentRoute =
                    navController.currentBackStackEntryAsState()
                        .value?.destination?.route

                items.forEach { item ->

                    NavigationBarItem(
                        selected = currentRoute == item.route,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo("home")
                                launchSingleTop = true
                            }
                        },
                        icon = {
                            Icon(item.icon, item.title)
                        },
                        label = { Text(item.title) }
                    )
                }
            }
        }

    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(padding)
        ) {
            composable("home") {

                val context = LocalContext.current

                val db = DatabaseProvider.getDatabase(context)
                val repo = GroceryRepository(db.groceryDao())

                val viewModel: HomeViewModel =
                    viewModel(
                        factory = HomeViewModelFactory(repo)
                    )

                HomeScreen(navController, viewModel)
            }
            composable("grocery") {

                val context = LocalContext.current
                val db = DatabaseProvider.getDatabase(context)

                val viewModel: GroceryViewModel =
                    viewModel(
                        factory = GroceryViewModelFactory(
                            GroceryRepository(db.groceryDao())
                        )
                    )

                GroceryScreen(viewModel)
            }

//            composable("grocery") { GroceryScreen() }
            composable("cook") { CookScreen(recipeViewModel) }
            composable("profile") { ProfileScreen() }
            composable("scan") { ScanBillScreen() }
        }
    }
}
