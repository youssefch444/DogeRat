package com.sahha.ai.domain.model

data class Meal(
    val id: Long = 0,
    val mealName: String,
    val calories: Int,
    val protein: Double = 0.0,
    val carbs: Double = 0.0,
    val fat: Double = 0.0,
    val imageUri: String?,
    val dateCreated: Long = System.currentTimeMillis()
)
