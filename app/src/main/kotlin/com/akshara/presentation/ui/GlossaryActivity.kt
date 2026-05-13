package com.akshara.presentation.ui

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.MaterialTheme
import com.akshara.presentation.ui.compose.GlossaryScreen

class GlossaryActivity : AppCompatActivity() {

    private val glossaryItems = listOf(
        Pair("Acceleration", "The rate of change of velocity."),
        Pair("Algebra", "A branch of mathematics dealing with symbols."),
        Pair("Alloy", "A metal made by combining two or more elements."),
        Pair("Democracy", "A system of government by the whole population."),
        Pair("Friction", "The resistance that one surface or object encounters when moving over another."),
        Pair("Inertia", "The resistance of an object to changes in its state of motion."),
        Pair("Photosynthesis", "The process by which plants use sunlight to synthesize foods."),
        Pair("Trigonometry", "The study of relationships in triangles.")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            MaterialTheme {
                GlossaryScreen(
                    glossaryItems = glossaryItems,
                    onBackClick = { finish() }
                )
            }
        }
    }
}
