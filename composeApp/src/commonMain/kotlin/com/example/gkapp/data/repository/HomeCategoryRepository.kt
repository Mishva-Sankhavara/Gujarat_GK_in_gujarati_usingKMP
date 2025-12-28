package com.example.gkapp.data.repository

import com.example.gkapp.data.model.HomeCategory
import kotlinx.coroutines.flow.Flow

interface HomeCategoryRepository {
    fun getCategories(): Flow<List<HomeCategory>>
}
