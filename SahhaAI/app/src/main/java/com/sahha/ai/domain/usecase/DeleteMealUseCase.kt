package com.sahha.ai.domain.usecase

import com.sahha.ai.data.repository.MealRepository
import com.sahha.ai.domain.model.Meal
import javax.inject.Inject

class DeleteMealUseCase @Inject constructor(
    private val mealRepository: MealRepository
) {
    
    suspend operator fun invoke(meal: Meal) {
        mealRepository.deleteMeal(meal)
    }
}
