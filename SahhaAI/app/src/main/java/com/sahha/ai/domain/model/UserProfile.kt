package com.sahha.ai.domain.model

data class UserProfile(
    val id: Long = 1,
    val name: String = "",
    val weight: Double = 0.0,
    val height: Double = 0.0,
    val targetCalories: Int = 2000,
    val age: Int = 30,
    val gender: Gender = Gender.MALE
)

enum class Gender {
    MALE,
    FEMALE
}
