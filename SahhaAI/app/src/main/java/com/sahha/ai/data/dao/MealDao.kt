package com.sahha.ai.data.dao

import androidx.room.*
import com.sahha.ai.data.entity.MealEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MealDao {
    
    @Query("SELECT * FROM meals ORDER BY dateCreated DESC")
    fun getAllMeals(): Flow<List<MealEntity>>
    
    @Query("SELECT * FROM meals WHERE dateCreated >= :startOfDay AND dateCreated < :endOfDay")
    fun getMealsForDay(startOfDay: Long, endOfDay: Long): Flow<List<MealEntity>>
    
    @Query("SELECT SUM(calories) FROM meals WHERE dateCreated >= :startOfDay AND dateCreated < :endOfDay")
    fun getTotalCaloriesForDay(startOfDay: Long, endOfDay: Long): Flow<Int?>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeal(meal: MealEntity): Long
    
    @Delete
    suspend fun deleteMeal(meal: MealEntity)
    
    @Query("DELETE FROM meals WHERE id = :mealId")
    suspend fun deleteMealById(mealId: Long)
    
    @Query("SELECT * FROM meals WHERE id = :id")
    suspend fun getMealById(id: Long): MealEntity?
}
