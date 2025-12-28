package com.example.gkapp.ui.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gkapp.data.model.Question
import com.example.gkapp.data.repository.QuizRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class QuizViewModel(
    private val repository: QuizRepository
) : ViewModel() {

    private val _questions = MutableStateFlow<List<Question>>(emptyList())
    val questions: StateFlow<List<Question>> = _questions.asStateFlow()

    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex.asStateFlow()

    private val _score = MutableStateFlow(0)
    val score: StateFlow<Int> = _score.asStateFlow()
    
    // State to track if an option is selected and if it's correct
    private val _selectedOptionIndex = MutableStateFlow<Int?>(null)
    val selectedOptionIndex: StateFlow<Int?> = _selectedOptionIndex.asStateFlow()

    private val _isAnswerCorrect = MutableStateFlow<Boolean?>(null)
    val isAnswerCorrect: StateFlow<Boolean?> = _isAnswerCorrect.asStateFlow()
    
    private val _isQuizFinished = MutableStateFlow(false)
    val isQuizFinished: StateFlow<Boolean> = _isQuizFinished.asStateFlow()

    fun loadQuestions(categoryId: Int) {
        viewModelScope.launch {
            repository.getQuestions(categoryId).collect {
                _questions.value = it.shuffled() // Shuffle questions? Optional.
                _currentQuestionIndex.value = 0
                _score.value = 0
                _isQuizFinished.value = false
                resetSelection()
            }
        }
    }

    fun selectOption(optionIndex: Int) {
        if (_selectedOptionIndex.value != null) return // Already answered

        _selectedOptionIndex.value = optionIndex
        val currentQuestion = _questions.value.getOrNull(_currentQuestionIndex.value)
        
        if (currentQuestion != null) {
            val isCorrect = currentQuestion.correctAnswers.contains(optionIndex)
            _isAnswerCorrect.value = isCorrect
            if (isCorrect) {
                _score.value += 1
            }
        }
    }

    fun nextQuestion() {
        if (_currentQuestionIndex.value < _questions.value.size - 1) {
            _currentQuestionIndex.value += 1
            resetSelection()
        } else {
            _isQuizFinished.value = true
        }
    }
    
    private fun resetSelection() {
        _selectedOptionIndex.value = null
        _isAnswerCorrect.value = null
    }
}
