package com.example.gkapp.data.repository

import com.example.gkapp.data.model.Question
import gkapp.composeapp.generated.resources.Res
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.ExperimentalResourceApi

class QuizRepositoryImpl : QuizRepository {
    
    @OptIn(ExperimentalResourceApi::class)
    override fun getQuestions(categoryId: Int): Flow<List<Question>> = flow {
        try {
            // Trying to use getUri path based approach
            val bytes = Res.readBytes("files/questions.json")
            val jsonString = bytes.decodeToString()
            val questions = Json.decodeFromString<List<Question>>(jsonString)
            emit(questions.filter { it.categoryId == categoryId })
        } catch (e: Exception) {
            e.printStackTrace()
            emit(emptyList())
        }
    }
}
