package com.example.gkapp.ui.quiz

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gkapp.data.model.Question

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    onBack: () -> Unit
) {
    val questions by viewModel.questions.collectAsState()
    val currentIndex by viewModel.currentQuestionIndex.collectAsState()
    val selectedOptionIndex by viewModel.selectedOptionIndex.collectAsState()
    val isAnswerCorrect by viewModel.isAnswerCorrect.collectAsState()
    val isQuizFinished by viewModel.isQuizFinished.collectAsState()
    val score by viewModel.score.collectAsState()

    val currentQuestion = questions.getOrNull(currentIndex)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Quiz", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF255E9F))
            )
        }
    ) { paddingValues ->
        if (isQuizFinished) {
            QuizResultView(score = score, total = questions.size, onBack = onBack)
        } else if (currentQuestion != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(Color(0xFFF0F4F8))
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Progress
                Text(
                    text = "Question ${currentIndex + 1}/${questions.size}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Gray,
                    modifier = Modifier.align(Alignment.Start)
                )
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / questions.size },
                    modifier = Modifier.fillMaxWidth().height(8.dp),
                    color = Color(0xFF255E9F),
                    trackColor = Color.LightGray,
                )
                
                Spacer(modifier = Modifier.height(24.dp))

                // Question Box
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Text(
                        text = currentQuestion.questionText,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(24.dp).fillMaxWidth()
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Options
                currentQuestion.options.forEachIndexed { index, option ->
                    val isSelected = selectedOptionIndex == index
                    val isCorrectAnswer = currentQuestion.correctAnswers.contains(index)
                    // Determine color logic
                    // If selected: check if correct. If correct -> Green, else -> Red.
                    // If not selected but answer revealed (selectedOptionIndex != null):
                    // If this is correct answer -> Green (show correct answer).
                    
                    var containerColor = Color.White
                    var contentColor = Color.Black
                    var borderColor = Color.Transparent
                    
                    if (selectedOptionIndex != null) {
                        if (isSelected) {
                             if (isAnswerCorrect == true) {
                                 containerColor = Color(0xFF4CAF50) // Green
                                 contentColor = Color.White
                                 borderColor = Color(0xFF4CAF50)
                             } else {
                                 containerColor = Color(0xFFF44336) // Red
                                 contentColor = Color.White
                                 borderColor = Color(0xFFF44336)
                             }
                        } else if (isCorrectAnswer) {
                             // Show correct answer if wrong one was selected
                             containerColor = Color(0xFF4CAF50).copy(alpha = 0.2f)
                             borderColor = Color(0xFF4CAF50)
                        }
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clickable(enabled = selectedOptionIndex == null) {
                                viewModel.selectOption(index)
                            },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = containerColor),
                        border = BorderStroke(1.dp, if (selectedOptionIndex == null) Color.LightGray else borderColor)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = option,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium,
                                color = contentColor,
                                modifier = Modifier.weight(1f)
                            )
                            if (isSelected) {
                                if (isAnswerCorrect == true) {
                                    Icon(Icons.Filled.Check, null, tint = Color.White)
                                } else {
                                    Icon(Icons.Filled.Close, null, tint = Color.White)
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                // Next Button
                if (selectedOptionIndex != null) {
                    Button(
                        onClick = { viewModel.nextQuestion() },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF255E9F))
                    ) {
                        Text("NEXT", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        } else {
             Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                 CircularProgressIndicator()
             }
        }
    }
}

@Composable
fun QuizResultView(score: Int, total: Int, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F4F8))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
         Text(
             text = "Quiz Completed!",
             fontSize = 28.sp,
             fontWeight = FontWeight.Bold,
             color = Color(0xFF255E9F)
         )
         Spacer(modifier = Modifier.height(16.dp))
         Text(
             text = "Your Score",
             fontSize = 20.sp,
             color = Color.Gray
         )
         Text(
             text = "$score / $total",
             fontSize = 48.sp,
             fontWeight = FontWeight.ExtraBold,
             color = Color.Black
         )
         Spacer(modifier = Modifier.height(32.dp))
         Button(
             onClick = onBack,
             modifier = Modifier.fillMaxWidth().height(56.dp),
             colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF255E9F))
         ) {
             Text("BACK TO HOME", fontSize = 18.sp)
         }
    }
}
