package com.example.gkapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import org.jetbrains.compose.ui.tooling.preview.Preview

import com.example.gkapp.data.repository.HomeCategoryRepositoryImpl
import com.example.gkapp.ui.home.HomeViewModel
import com.example.gkapp.ui.home.HomeScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gkapp.ui.challenge.ChooseChallengeScreen
import com.example.gkapp.ui.challenge.ChooseChallengeViewModel

import com.example.gkapp.data.repository.QuizRepositoryImpl
import com.example.gkapp.ui.quiz.QuizScreen
import com.example.gkapp.ui.quiz.QuizViewModel

@Composable
@Preview
fun App() {
    MaterialTheme {
        val repository = remember { HomeCategoryRepositoryImpl() }
        val viewModel = viewModel { HomeViewModel(repository) }
        
        val navController = rememberNavController()

        NavHost(navController = navController, startDestination = "home") {
            composable("home") {
                HomeScreen(
                    viewModel = viewModel,
                    onCategoryClick = { categoryId ->
                        navController.navigate("choose_challenge/$categoryId")
                    }
                )
            }
            composable("choose_challenge/{categoryId}") { backStackEntry ->
                val categoryId = backStackEntry.arguments?.getString("categoryId") ?: ""
                val challengeViewModel = viewModel { ChooseChallengeViewModel() }
                ChooseChallengeScreen(
                    viewModel = challengeViewModel,
                    onBack = { navController.popBackStack() },
                    categoryTitle = "Challenge",
                    onStartQuiz = { mode ->
                        navController.navigate("quiz/$categoryId/$mode")
                    }
                )
            }
            composable("quiz/{categoryId}/{mode}") { backStackEntry ->
                val categoryId = backStackEntry.arguments?.getString("categoryId")?.toIntOrNull() ?: 0
                val mode = backStackEntry.arguments?.getString("mode") ?: "single"
                
                // Create ViewModel with Repository
                val quizRepository = remember { QuizRepositoryImpl() }
                val quizViewModel = viewModel { QuizViewModel(quizRepository) }
                
                // Trigger loading questions
                LaunchedEffect(categoryId) {
                    quizViewModel.loadQuestions(categoryId)
                }
                
                QuizScreen(
                    viewModel = quizViewModel,
                    onBack = { navController.popBackStack("choose_challenge/$categoryId", inclusive = false) } // Go back to challenge screen
                )
            }
        }
    }
}