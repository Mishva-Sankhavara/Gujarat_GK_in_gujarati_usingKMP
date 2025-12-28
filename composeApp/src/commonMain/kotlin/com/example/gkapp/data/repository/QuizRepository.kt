package com.example.gkapp.data.repository

import com.example.gkapp.data.model.Question
import kotlinx.coroutines.flow.Flow

interface QuizRepository {
    fun getQuestions(categoryId: Int): Flow<List<Question>>
}
