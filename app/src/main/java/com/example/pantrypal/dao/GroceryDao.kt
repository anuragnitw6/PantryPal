package com.example.pantrypal.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.pantrypal.entities.GroceryItem
import kotlinx.coroutines.flow.Flow

@Dao
interface GroceryDao {

    // Insert new item
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: GroceryItem)

    // Update item
    @Update
    suspend fun update(item: GroceryItem)

    // Delete item
    @Delete
    suspend fun delete(item: GroceryItem)

    // Get all items
    @Query("SELECT * FROM grocery ORDER BY name ASC")
    fun getAll(): Flow<List<GroceryItem>>

    // Find by name (for updating quantity)
    @Query("SELECT * FROM grocery WHERE name = :name LIMIT 1")
    suspend fun getByName(name: String): GroceryItem?

    @Query("SELECT COUNT(*) FROM grocery")
    suspend fun getTotalItemCount(): Int


    @Query("""
    SELECT * FROM grocery
    WHERE quantity <= lowStockThreshold
""")
    suspend fun getLowStockItems(): List<GroceryItem>


    @Query("""
    SELECT * FROM grocery
    WHERE expiryDate IS NOT NULL
    AND expiryDate < :futureTime
""")
    suspend fun getExpiringItems(futureTime: Long): List<GroceryItem>
}
