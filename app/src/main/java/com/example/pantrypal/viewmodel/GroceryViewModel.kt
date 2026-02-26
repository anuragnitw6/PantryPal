package com.example.pantrypal.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pantrypal.entities.GroceryItem
import com.example.pantrypal.repository.GroceryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
class GroceryViewModel(
    private val repository: GroceryRepository
) : ViewModel() {

    val items: StateFlow<List<GroceryItem>> =
        repository.getAll()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )

    fun addItem(item: GroceryItem) {
        viewModelScope.launch {
            repository.insert(item)
        }
    }

    fun deleteItem(item: GroceryItem) {
        viewModelScope.launch {
            repository.delete(item)
        }
    }
}