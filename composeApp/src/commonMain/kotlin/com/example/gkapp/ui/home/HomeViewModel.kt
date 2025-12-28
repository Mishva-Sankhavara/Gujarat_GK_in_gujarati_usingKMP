package com.example.gkapp.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gkapp.data.model.HomeCategory
import com.example.gkapp.data.repository.HomeCategoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: HomeCategoryRepository
) : ViewModel() {

    private val _categories = MutableStateFlow<List<HomeCategory>>(emptyList())
    val categories: StateFlow<List<HomeCategory>> = _categories.asStateFlow()

    init {
        fetchCategories()
    }

    private fun fetchCategories() {
        viewModelScope.launch {
            repository.getCategories().collect {
                _categories.value = it
            }
        }
    }
}
