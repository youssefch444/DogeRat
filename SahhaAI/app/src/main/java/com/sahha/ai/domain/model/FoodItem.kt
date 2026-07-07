package com.sahha.ai.domain.model

data class FoodItem(
    val id: String,
    val name: String,
    val nameArabic: String,
    val calories: Int,
    val protein: Double,
    val carbs: Double,
    val fat: Double,
    val category: FoodCategory,
    val imageUrl: String? = null
)

enum class FoodCategory {
    MOROCCAN,
    ARAB,
    OTHER
}
