package com.akshara.data.model

import java.io.Serializable

data class ReviewItem(
    val questionText: String,
    val selectedOptionText: String,
    val correctOptionText: String,
    val explanation: String,
    val isCorrect: Boolean
) : Serializable
