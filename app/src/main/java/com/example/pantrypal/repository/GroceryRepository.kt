package com.example.pantrypal.repository

import com.example.pantrypal.dao.GroceryDao
import com.example.pantrypal.entities.GroceryItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GroceryRepository(
    private val groceryDao: GroceryDao
) {

    suspend fun updateGrocery(items: List<GroceryItem>) {

        items.forEach { item ->

            val existing = groceryDao.getByName(item.name)

            if (existing != null) {

                groceryDao.update(
                    existing.copy(
                        quantity =
                            existing.quantity + item.quantity
                    )
                )

            } else {

                groceryDao.insert(item)
            }
        }
    }
    fun getAll(): Flow<List<GroceryItem>> =
        groceryDao.getAll()

    suspend fun insert(item: GroceryItem) =
        groceryDao.insert(item)

    suspend fun delete(item: GroceryItem) =
        groceryDao.delete(item)

    suspend fun getTotalItems() =
        groceryDao.getTotalItemCount()

    suspend fun getLowStockItems() =
        groceryDao.getLowStockItems()

    suspend fun getExpiringSoonItems(): List<GroceryItem> {

        val threeDays =
            System.currentTimeMillis() +
                    3 * 24 * 60 * 60 * 1000

        return groceryDao.getExpiringItems(threeDays)
    }
    fun getIngredientNames(): Flow<List<String>> =
        groceryDao.getAll().map { list ->
            list.map { it.name }
        }
}
