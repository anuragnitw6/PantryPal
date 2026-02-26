package com.example.pantrypal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.pantrypal.repository.GroceryRepository
import com.example.pantrypal.viewmodel.HomeViewModel

class HomeViewModelFactory(
    private val repository: GroceryRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return HomeViewModel(repository) as T
    }
}