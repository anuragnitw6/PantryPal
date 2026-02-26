package com.example.pantrypal.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.pantrypal.dao.GroceryDao
import com.example.pantrypal.entities.GroceryItem

@Database(
    entities = [GroceryItem::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun groceryDao(): GroceryDao
}
