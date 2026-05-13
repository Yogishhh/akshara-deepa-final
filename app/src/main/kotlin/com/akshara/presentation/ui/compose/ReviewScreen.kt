package com.akshara.presentation.ui.compose

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.akshara.data.model.ReviewItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReviewScreen(
    score: Int,
    total: Int,
    reviewItems: List<ReviewItem>,
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Quiz Review",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        },
        containerColor = Color(0xFFF5F5F5)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(
                text = "Score: $score/$total",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = if (score >= total / 2.0) Color(0xFF48BB78) else Color(0xFFE53E3E),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(reviewItems) { item ->
                    ReviewCard(item)
                }
            }
        }
    }
}

@Composable
fun ReviewCard(item: ReviewItem) {
    val cardColor = if (item.isCorrect) Color(0xFFC6F6D5) else Color(0xFFFED7D7)
    val indicatorColor = if (item.isCorrect) Color(0xFF48BB78) else Color(0xFFE53E3E)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = item.questionText,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Your Answer: ${item.selectedOptionText}",
                fontSize = 14.sp,
                color = indicatorColor,
                fontWeight = FontWeight.SemiBold
            )

            if (!item.isCorrect) {
                Text(
                    text = "Correct Answer: ${item.correctOptionText}",
                    fontSize = 14.sp,
                    color = Color(0xFF48BB78),
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Explanation: ${item.explanation}",
                fontSize = 14.sp,
                color = Color.DarkGray
            )
        }
    }
}
