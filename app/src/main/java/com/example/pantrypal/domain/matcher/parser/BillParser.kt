package com.example.pantrypal.domain.matcher.parser

import com.example.pantrypal.entities.GroceryItem


object BillParser {

    fun extractItems(text: String): List<GroceryItem> {

        val items = mutableListOf<GroceryItem>()

        text.lines().forEach { line ->

            val parts = line.split(" ")

            if (parts.size >= 2) {

                val name = parts[0]

                items.add(
                    GroceryItem(
                        name = name,
                        quantity = 1f,
                        unit = "pcs",
                        expiryDate = null
                    )
                )
            }
        }

        return items
    }
}
