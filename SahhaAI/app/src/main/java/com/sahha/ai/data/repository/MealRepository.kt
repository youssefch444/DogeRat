package com.sahha.ai.data.repository

import com.sahha.ai.data.dao.MealDao
import com.sahha.ai.data.entity.MealEntity
import com.sahha.ai.domain.model.Meal
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MealRepository @Inject constructor(
    private val mealDao: MealDao
) {
    
    val allMeals: Flow<List<Meal>> = mealDao.getAllMeals()
        .map { entities -> entities.map { it.toDomainModel() } }
    
    fun getMealsForDay(startOfDay: Long, endOfDay: Long): Flow<List<Meal>> {
        return mealDao.getMealsForDay(startOfDay, endOfDay)
            .map { entities -> entities.map { it.toDomainModel() } }
    }
    
    fun getTotalCaloriesForDay(startOfDay: Long, endOfDay: Long): Flow<Int> {
        return mealDao.getTotalCaloriesForDay(startOfDay, endOfDay)
            .map { it ?: 0 }
    }
    
    suspend fun insertMeal(meal: Meal): Long {
        return mealDao.insertMeal(meal.toEntity())
    }
    
    suspend fun deleteMeal(meal: Meal) {
        mealDao.deleteMeal(meal.toEntity())
    }
    
    suspend fun deleteMealById(mealId: Long) {
        mealDao.deleteMealById(mealId)
    }
    
    suspend fun getMealById(id: Long): Meal? {
        return mealDao.getMealById(id)?.toDomainModel()
    }
}

// Extension functions for conversion
fun MealEntity.toDomainModel(): Meal {
    return Meal(
        id = this.id,
        mealName = this.mealName,
        calories = this.calories,
        protein = this.protein,
        carbs = this.carbs,
        fat = this.fat,
        imageUri = this.imageUri,
        dateCreated = this.dateCreated
    )
}

fun Meal.toEntity(): MealEntity {
    return MealEntity(
        id = this.id,
        mealName = this.mealName,
        calories = this.calories,
        protein = this.protein,
        carbs = this.carbs,
        fat = this.fat,
        imageUri = this.imageUri,
        dateCreated = this.dateCreated
    )
}
