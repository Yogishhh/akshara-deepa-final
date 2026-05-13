package com.akshara.presentation.ui

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.lifecycleScope
import com.akshara.data.database.AksharaDatabase
import com.akshara.domain.repository.AksharaRepository
import com.akshara.presentation.ui.compose.ProfileScreen
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class ProfileActivity : AppCompatActivity() {

    private var streak by mutableStateOf(0)
    private var badges by mutableStateOf(0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dao = AksharaDatabase.getDatabase(this).aksharaDao()
        val repository = AksharaRepository(dao)

        lifecycleScope.launch {
            val progress = repository.getUserProgress().firstOrNull()
            if (progress != null) {
                streak = progress.dailyGoalStreak
                badges = progress.badgesEarned
            }
        }

        var isNightMode by mutableStateOf(AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES)

        setContent {
            MaterialTheme {
                ProfileScreen(
                    streak = streak,
                    badges = badges,
                    isDarkMode = isNightMode,
                    onDarkModeChanged = { checked ->
                        isNightMode = checked
                        if (checked) {
                            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                        } else {
                            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                        }
                    },
                    onBackClicked = { finish() }
                )
            }
        }
    }
}
