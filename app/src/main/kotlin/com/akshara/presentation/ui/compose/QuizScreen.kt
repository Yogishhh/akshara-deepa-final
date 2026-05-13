package com.akshara.presentation.ui.compose

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.akshara.data.model.Question
import kotlinx.coroutines.delay

@Composable
fun QuizScreen(
    chapterTitle: String,
    questions: List<Question>,
    onQuizFinished: (score: Int, total: Int, reviewItems: List<com.akshara.data.model.ReviewItem>) -> Unit
) {
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var timeLeft by remember { mutableIntStateOf(15 * 60) } // 15 mins
    var selectedOption by remember { mutableStateOf<Char?>(null) }
    var reviewItems = remember { mutableStateListOf<com.akshara.data.model.ReviewItem>() }

    // Timer effect
    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(1000L)
            timeLeft--
        }
        onQuizFinished(score, questions.size, reviewItems)
    }

    if (questions.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No questions available.")
        }
        return
    }

    val question = questions[currentQuestionIndex]
    val minutes = timeLeft / 60
    val seconds = timeLeft % 60
    val timerText = String.format("%02d:%02d", minutes, seconds)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = chapterTitle,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Question ${currentQuestionIndex + 1}/${questions.size}",
                fontSize = 16.sp,
                color = Color.Gray
            )
            Text(
                text = timerText,
                fontSize = 16.sp,
                color = Color.Red,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = question.text,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            lineHeight = 28.sp,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        val options = listOf(
            'A' to question.optionA,
            'B' to question.optionB,
            'C' to question.optionC,
            'D' to question.optionD
        )

        options.forEach { (charId, text) ->
            val isSelected = selectedOption == charId
            val isCorrect = charId == question.correctOption
            
            val containerColor = when {
                selectedOption == null -> Color.White // default
                isCorrect -> Color(0xFF48BB78) // green if correct
                isSelected -> Color(0xFFF56565) // red if selected and wrong
                else -> Color.White
            }

            val textColor = if (containerColor == Color.White) Color.Black else Color.White

            Button(
                onClick = {
                    if (selectedOption == null) {
                        selectedOption = charId
                        val isAnswerCorrect = (charId == question.correctOption)
                        if (isAnswerCorrect) score++
                        
                        reviewItems.add(
                            com.akshara.data.model.ReviewItem(
                                questionText = question.text,
                                selectedOptionText = text,
                                correctOptionText = options.find { it.first == question.correctOption }?.second ?: "",
                                explanation = question.explanation,
                                isCorrect = isAnswerCorrect
                            )
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = containerColor),
                shape = RoundedCornerShape(8.dp),
                enabled = selectedOption == null || containerColor != Color.White
            ) {
                Text(
                    text = "$charId) $text",
                    color = textColor,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(8.dp),
                    textAlign = TextAlign.Start
                )
            }
        }

        // Auto transition after answer
        LaunchedEffect(selectedOption) {
            if (selectedOption != null) {
                delay(1500L)
                if (currentQuestionIndex < questions.size - 1) {
                    currentQuestionIndex++
                    selectedOption = null
                } else {
                    onQuizFinished(score, questions.size, reviewItems)
                }
            }
        }
    }
}
