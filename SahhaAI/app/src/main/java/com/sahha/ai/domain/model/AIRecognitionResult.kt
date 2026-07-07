package com.sahha.ai.domain.model

data class AIRecognitionResult(
    val foodName: String,
    val foodNameArabic: String,
    val confidence: Float,
    val estimatedCalories: Int,
    val protein: Double,
    val carbs: Double,
    val fat: Double,
    val alternatives: List<FoodSuggestion> = emptyList()
)

data class FoodSuggestion(
    val foodName: String,
    val foodNameArabic: String,
    val calories: Int,
    val confidence: Float
)
