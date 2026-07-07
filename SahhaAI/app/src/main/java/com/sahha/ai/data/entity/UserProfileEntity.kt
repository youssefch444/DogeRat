package com.sahha.ai.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey
    val id: Long = 1,
    val name: String = "",
    val weight: Double = 0.0,
    val height: Double = 0.0,
    val targetCalories: Int = 2000,
    val age: Int = 30,
    val gender: String = "MALE"
)
