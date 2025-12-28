package com.example.gkapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Question(
    val id: Int,
    val categoryId: Int,
    val type: String, // "single", "multiple", "truefalse"
    val questionText: String,
    val options: List<String>,
    val correctAnswers: List<Int> // Indices of correct answers
)
