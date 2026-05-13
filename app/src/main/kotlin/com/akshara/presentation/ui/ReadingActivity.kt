package com.akshara.presentation.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.lifecycleScope
import com.akshara.data.database.AksharaDatabase
import com.akshara.domain.repository.AksharaRepository
import com.akshara.presentation.ui.compose.ReadingScreen
import kotlinx.coroutines.launch

class ReadingActivity : AppCompatActivity() {

    private var contentText by mutableStateOf("Loading...")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val chapterId = intent.getIntExtra("CHAPTER_ID", -1)
        val chapterTitle = intent.getStringExtra("CHAPTER_TITLE") ?: "Reading"

        val dao = AksharaDatabase.getDatabase(this).aksharaDao()
        val repository = AksharaRepository(dao)

        lifecycleScope.launch {
            if (chapterId != -1) {
                val chapter = repository.getChapterById(chapterId)
                if (chapter != null) {
                    contentText = chapter.content
                } else {
                    contentText = "Failed to load reading material."
                }
            }
        }
        
        setContent {
            MaterialTheme {
                ReadingScreen(
                    chapterTitle = chapterTitle,
                    content = contentText,
                    onBackClick = { finish() },
                    onTakeQuizClick = {
                        val intent = Intent(this@ReadingActivity, QuizActivity::class.java).apply {
                            putExtra("CHAPTER_ID", chapterId)
                            putExtra("CHAPTER_TITLE", chapterTitle)
                        }
                        startActivity(intent)
                        finish()
                    }
                )
            }
        }
    }
}
