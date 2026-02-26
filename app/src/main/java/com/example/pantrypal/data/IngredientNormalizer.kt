package com.example.pantrypal.data

fun normalizeItems(rawItems: List<String>): List<String> {

    return rawItems.mapNotNull { raw ->

        val cleaned =
            raw.lowercase()
                .replace(Regex("[^a-z ]"), "")
                .trim()

        // Find closest match in dictionary
        IngredientDictionary.items.find { dict ->
            cleaned.contains(dict)
        }
    }.distinct()
}