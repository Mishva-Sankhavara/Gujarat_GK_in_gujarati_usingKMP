package com.example.gkapp.ui.challenge

import gkapp.composeapp.generated.resources.Res
import gkapp.composeapp.generated.resources.ic_single_choice
import gkapp.composeapp.generated.resources.ic_multiple_choice
import gkapp.composeapp.generated.resources.ic_true_false
import androidx.lifecycle.ViewModel
import androidx.compose.ui.graphics.Color
import com.example.gkapp.data.model.ChallengeOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ChooseChallengeViewModel : ViewModel() {

    private val _options = MutableStateFlow(
        listOf(
            ChallengeOption(
                id = "single",
                title = "SINGLE CHOICE QUESTIONS",
                subtitle = "Pick one correct answer",
                icon = Res.drawable.ic_single_choice,
                color = Color(0xFFF5C02F) // Yellow/Orange
            ),
            ChallengeOption(
                id = "multiple",
                title = "MULTIPLE CHOICE QUESTIONS",
                subtitle = "Select all correct answers",
                icon = Res.drawable.ic_multiple_choice,
                color = Color(0xFF255E9F) // Blue
            ),
            ChallengeOption(
                id = "truefalse",
                title = "TRUE OR FALSE",
                subtitle = "Decide if the statement is correct",
                icon = Res.drawable.ic_true_false,
                color = Color(0xFF00CED1) // Cyan/Teal
            )
        )
    )
    val options: StateFlow<List<ChallengeOption>> = _options.asStateFlow()

    private val _selectedOptionId = MutableStateFlow<String?>(null)
    val selectedOptionId: StateFlow<String?> = _selectedOptionId.asStateFlow()

    fun selectOption(id: String) {
        _selectedOptionId.value = id
    }
}
