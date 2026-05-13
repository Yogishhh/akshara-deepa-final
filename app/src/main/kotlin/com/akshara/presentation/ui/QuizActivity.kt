package com.akshara.presentation.ui

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.lifecycleScope
import com.akshara.data.database.AksharaDatabase
import com.akshara.data.model.Question
import com.akshara.domain.repository.AksharaRepository
import com.akshara.presentation.ui.compose.QuizScreen
import kotlinx.coroutines.launch

class QuizActivity : AppCompatActivity() {

    private lateinit var repository: AksharaRepository
    private var questions by mutableStateOf<List<Question>>(emptyList())
    private var chapterId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        chapterId = intent.getIntExtra("CHAPTER_ID", -1)
        val chapterTitle = intent.getStringExtra("CHAPTER_TITLE") ?: "Quiz"

        val dao = AksharaDatabase.getDatabase(this).aksharaDao()
        repository = AksharaRepository(dao)

        lifecycleScope.launch {
            if (chapterId != -1) {
                questions = repository.getQuestionsForChapter(chapterId)
            }
        }

        setContent {
            MaterialTheme {
                QuizScreen(
                    chapterTitle = chapterTitle,
                    questions = questions,
                    onQuizFinished = { score, total, reviewItems ->
                        finishQuiz(score, total, reviewItems)
                    }
                )
            }
        }
    }

    private fun finishQuiz(score: Int, total: Int, reviewItems: List<com.akshara.data.model.ReviewItem>) {
        lifecycleScope.launch {
            repository.submitQuizResult(chapterId, score, total)
            
            // Mark chapter as completed if they score >= 50%
            val passScore = total / 2.0
            if (score >= passScore) {
                repository.updateChapterStatus(chapterId, true)
            }
            
            val intent = android.content.Intent(this@QuizActivity, ReviewActivity::class.java).apply {
                putExtra("SCORE", score)
                putExtra("TOTAL", total)
                putExtra("REVIEW_ITEMS", ArrayList(reviewItems))
            }
            startActivity(intent)
            finish()
        }
    }
}
