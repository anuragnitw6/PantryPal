package com.example.pantrypal

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pantrypal.entities.GroceryItem
import com.example.pantrypal.viewmodel.GroceryViewModel

@Composable
fun GroceryScreen(viewModel: GroceryViewModel) {

    val items by viewModel.items.collectAsState()

    var showDialog by remember { mutableStateOf(false) }

//    LaunchedEffect(true) {
//        viewModel.loadItems()
//    }

    Scaffold(

        floatingActionButton = {
            FloatingActionButton(
                onClick = { showDialog = true }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Item")
            }
        }

    ) { padding ->

        if (items.isEmpty()) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No grocery items yet")
            }

        } else {

            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {

                items(items) { item ->

                    ListItem(
                        headlineContent = {
                            Text(item.name)
                        },
                        supportingContent = {
                            Text("${item.quantity} ${item.unit}")
                        },
                        trailingContent = {

                            IconButton(
                                onClick = {
                                    viewModel.deleteItem(item)
                                }
                            ) {
                                Icon(
                                    Icons.Default.Delete,
                                    contentDescription = "Delete"
                                )
                            }
                        }
                    )

                    Divider()
                }
            }
        }
    }

    if (showDialog) {
        AddItemDialog(
            onDismiss = { showDialog = false },
            onAdd = {
                viewModel.addItem(it)
                showDialog = false
            }
        )
    }
}
@Composable
fun AddItemDialog(
    onDismiss: () -> Unit,
    onAdd: (GroceryItem) -> Unit
) {

    var name by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }

    AlertDialog(

        onDismissRequest = onDismiss,

        confirmButton = {
            TextButton(onClick = {

                if (name.isNotBlank()) {
                    onAdd(
                        GroceryItem(
                            name = name,
                            quantity = quantity.toFloatOrNull() ?: 1f,
                            unit = "pcs",
                            expiryDate = null
                        )
                    )
                }

            }) {
                Text("Add")
            }
        },

        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },

        title = { Text("Add Grocery Item") },

        text = {

            Column {

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Item name") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = quantity,
                    onValueChange = { quantity = it },
                    label = { Text("Quantity") }
                )
            }
        }
    )
}
