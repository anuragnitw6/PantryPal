package com.example.pantrypal.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.pantrypal.viewmodel.HomeViewModel

@Composable
fun HomeScreen(navController: NavController,
               viewModel: HomeViewModel
) {
    val totalItems by viewModel.totalItems.collectAsState()
    val lowStock by viewModel.lowStockCount.collectAsState()
    val expiring by viewModel.expiringCount.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadInsights()
    }
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F7F7)),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        item { HeaderSection() }

        item { SearchBar() }
        item { QuickActionsRow(navController) }

        item { SectionTitle("Recommended Recipes") }

        item { RecipeCarousel() }

        item { SectionTitle("Pantry Insights") }

        item {
            InsightsCards(
                totalItems,
                lowStock,
                expiring
            )
        }
    }
}
@Composable
fun HeaderSection() {

    Column {

        Text(
            text = "Good Evening 👋",
            style = MaterialTheme.typography.titleMedium,
            color = Color.Gray
        )

        Text(
            text = "Anurag",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun SearchBar() {

    OutlinedTextField(
        value = "",
        onValueChange = {},
        leadingIcon = { Icon(Icons.Default.Search, null) },
        placeholder = { Text("Search recipes or ingredients") },
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        singleLine = true
    )
}
@Composable
fun QuickActionsRow(navController: NavController) {

    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        ActionButton(
            text = "Scan",
            icon = Icons.Default.CameraAlt
        ) {
            navController.navigate("scan")
        }

        ActionButton(
            text = "Add",
            icon = Icons.Default.Add
        ) {
            navController.navigate("grocery")
        }

        ActionButton(
            text = "Cook",
            icon = Icons.Default.Restaurant
        ) {
            navController.navigate("cook")
        }
    }
}

@Composable
fun ActionButton(
    text: String,
    icon: ImageVector,
    onClick: () -> Unit
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {

        Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.size(64.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(icon, text, tint = MaterialTheme.colorScheme.primary)
            }
        }

        Spacer(Modifier.height(6.dp))

        Text(text, style = MaterialTheme.typography.labelMedium)
    }
}
@Composable
fun SectionTitle(title: String) {

    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun RecipeCarousel() {

    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {

        items(5) {
            RecipeCard()
        }
    }
}

@Composable
fun RecipeCard() {

    Card(
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .width(180.dp)
            .height(160.dp)
    ) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFFFFA726), Color(0xFFFF7043))
                    )
                )
                .padding(12.dp)
        ) {

            Column(
                verticalArrangement = Arrangement.Bottom,
                modifier = Modifier.fillMaxSize()
            ) {

                Text(
                    "Paneer Butter Masala",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "25 min",
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }
    }
}
@Composable
fun InsightsCards(
    totalItems: Int,
    lowStock: Int,
    expiring: Int
) {

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

        InsightCard(
            "🛒 Pantry Items",
            "$totalItems items available"
        )

        InsightCard(
            "⚠️ Expiring Soon",
            "$expiring items expiring soon"
        )

        InsightCard(
            "🧊 Low Stock",
            "$lowStock items running low"
        )
    }
}
@Composable
fun InsightCard(title: String, subtitle: String) {

    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(Modifier.padding(16.dp)) {

            Text(title, fontWeight = FontWeight.Bold)

            Spacer(Modifier.height(4.dp))

            Text(
                subtitle,
                color = Color.Gray
            )
        }
    }
}