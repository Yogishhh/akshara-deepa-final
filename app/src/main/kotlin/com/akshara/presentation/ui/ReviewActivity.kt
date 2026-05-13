package com.akshara.presentation.ui

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.MaterialTheme
import com.akshara.data.model.ReviewItem
import com.akshara.presentation.ui.compose.ReviewScreen

class ReviewActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 0)
        
        @Suppress("UNCHECKED_CAST")
        val reviewItems = intent.getSerializableExtra("REVIEW_ITEMS") as? ArrayList<ReviewItem> ?: arrayListOf()

        setContent {
            MaterialTheme {
                ReviewScreen(
                    score = score,
                    total = total,
                    reviewItems = reviewItems,
                    onBackClick = { finish() }
                )
            }
        }
    }
}
