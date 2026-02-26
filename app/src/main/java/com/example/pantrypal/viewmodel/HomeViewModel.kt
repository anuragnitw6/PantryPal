package com.example.pantrypal.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pantrypal.repository.GroceryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: GroceryRepository
) : ViewModel() {

    private val _totalItems = MutableStateFlow(0)
    val totalItems: StateFlow<Int> = _totalItems

    private val _lowStockCount = MutableStateFlow(0)
    val lowStockCount: StateFlow<Int> = _lowStockCount

    private val _expiringCount = MutableStateFlow(0)
    val expiringCount: StateFlow<Int> = _expiringCount

    fun loadInsights() {

        viewModelScope.launch {

            _totalItems.value =
                repository.getTotalItems()

            _lowStockCount.value =
                repository.getLowStockItems().size

            _expiringCount.value =
                repository.getExpiringSoonItems().size
        }
    }
}