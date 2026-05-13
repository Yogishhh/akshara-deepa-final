package com.akshara.presentation.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.akshara.data.database.AksharaDatabase
import com.akshara.domain.repository.AksharaRepository
import com.akshara.presentation.ui.compose.ChapterListScreen

class ChapterListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val subjectId = intent.getIntExtra("SUBJECT_ID", -1)
        val subjectName = intent.getStringExtra("SUBJECT_NAME") ?: "Chapters"

        val dao = AksharaDatabase.getDatabase(this).aksharaDao()
        val repository = AksharaRepository(dao)

        val chaptersFlow = repository.getChaptersForSubject(subjectId)

        setContent {
            MaterialTheme {
                val chapters by chaptersFlow.collectAsState(initial = emptyList())
                ChapterListScreen(
                    subjectName = subjectName,
                    chapters = chapters,
                    onChapterClick = { chapter ->
                        val intent = Intent(this@ChapterListActivity, QuizActivity::class.java).apply {
                            putExtra("CHAPTER_ID", chapter.id)
                            putExtra("CHAPTER_TITLE", chapter.title)
                        }
                        startActivity(intent)
                    },
                    onBackClick = { finish() }
                )
            }
        }
    }
}
