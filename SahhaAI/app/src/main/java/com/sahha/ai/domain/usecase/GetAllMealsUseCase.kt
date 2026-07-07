package com.sahha.ai.domain.usecase

import com.sahha.ai.data.repository.MealRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllMealsUseCase @Inject constructor(
    private val mealRepository: MealRepository
) {
    
    operator fun invoke(): Flow<List<com.sahha.ai.domain.model.Meal>> {
        return mealRepository.allMeals
    }
}
