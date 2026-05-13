package com.akshara.presentation.ui

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.MaterialTheme
import com.akshara.presentation.ui.compose.FlashcardsScreen

class FlashcardsActivity : AppCompatActivity() {

    private val flashcards = listOf(
        Pair("Inertia", "The resistance of any physical object to any change in its velocity."),
        Pair("Photosynthesis", "Process used by plants to convert light energy into chemical energy."),
        Pair("Algebra", "A branch of mathematics dealing with symbols and the rules for manipulating those symbols."),
        Pair("Democracy", "A system of government by the whole population or all the eligible members of a state."),
        Pair("Alloy", "A metal made by combining two or more metallic elements.")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                FlashcardsScreen(
                    flashcards = flashcards,
                    onBackClick = { finish() }
                )
            }
        }
    }
}
