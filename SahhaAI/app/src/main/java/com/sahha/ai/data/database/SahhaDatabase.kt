package com.sahha.ai.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sahha.ai.data.dao.MealDao
import com.sahha.ai.data.dao.UserProfileDao
import com.sahha.ai.data.entity.MealEntity
import com.sahha.ai.data.entity.UserProfileEntity

@Database(
    entities = [MealEntity::class, UserProfileEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SahhaDatabase : RoomDatabase() {
    
    abstract fun mealDao(): MealDao
    abstract fun userProfileDao(): UserProfileDao
    
    companion object {
        const val DATABASE_NAME = "sahha_database"
    }
}
