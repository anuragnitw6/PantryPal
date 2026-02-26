package com.example.pantrypal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProfileScreen() {

    var notificationsEnabled by remember { mutableStateOf(true) }
    var darkModeEnabled by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            "Settings",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(Modifier.height(20.dp))

        // ---------- APP STATS ----------
        Card {
            Column(Modifier.padding(16.dp)) {

                Text(
                    "Pantry Overview",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(Modifier.height(12.dp))

                Text("🛒 Total Items: 24")
                Text("⚠️ Expiring Soon: 3")
                Text("🧊 Low Stock: 5")
            }
        }

        Spacer(Modifier.height(20.dp))

        // ---------- PREFERENCES ----------
        Text(
            "Preferences",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(Modifier.height(8.dp))

        ListItem(
            headlineContent = { Text("Notifications") },
            supportingContent = { Text("Expiry & low-stock alerts") },
            leadingContent = {
                Icon(Icons.Default.Notifications, null)
            },
            trailingContent = {
                Switch(
                    checked = notificationsEnabled,
                    onCheckedChange = { notificationsEnabled = it }
                )
            }
        )

        ListItem(
            headlineContent = { Text("Dark Mode") },
            leadingContent = {
                Icon(Icons.Default.DarkMode, null)
            },
            trailingContent = {
                Switch(
                    checked = darkModeEnabled,
                    onCheckedChange = { darkModeEnabled = it }
                )
            }
        )

        Spacer(Modifier.height(20.dp))

        // ---------- DATA MANAGEMENT ----------
        Text(
            "Data Management",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(Modifier.height(8.dp))

        ListItem(
            headlineContent = { Text("Export Pantry Data") },
            supportingContent = { Text("Save as CSV or backup file") },
            leadingContent = {
                Icon(Icons.Default.Upload, null)
            }
        )

        ListItem(
            headlineContent = { Text("Import Data") },
            leadingContent = {
                Icon(Icons.Default.Download, null)
            }
        )

        ListItem(
            headlineContent = { Text("Clear Pantry Data") },
            supportingContent = { Text("Delete all items permanently") },
            leadingContent = {
                Icon(Icons.Default.DeleteForever, null)
            }
        )

        Spacer(Modifier.height(20.dp))

        // ---------- ABOUT ----------
        Text(
            "About",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(Modifier.height(8.dp))

        ListItem(
            headlineContent = { Text("About PantryPal") },
            supportingContent = { Text("Version 1.0") },
            leadingContent = {
                Icon(Icons.Default.Info, null)
            }
        )

        ListItem(
            headlineContent = { Text("Privacy Policy") },
            leadingContent = {
                Icon(Icons.Default.Lock, null)
            }
        )

        ListItem(
            headlineContent = { Text("Contact Support") },
            leadingContent = {
                Icon(Icons.Default.Email, null)
            }
        )

        Spacer(Modifier.height(32.dp))
    }
}