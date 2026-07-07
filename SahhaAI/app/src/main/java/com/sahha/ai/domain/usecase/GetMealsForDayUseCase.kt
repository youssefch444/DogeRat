package com.sahha.ai.domain.usecase

import com.sahha.ai.data.repository.MealRepository
import com.sahha.ai.domain.model.Meal
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMealsForDayUseCase @Inject constructor(
    private val mealRepository: MealRepository
) {
    
    operator fun invoke(startOfDay: Long, endOfDay: Long): Flow<List<Meal>> {
        return mealRepository.getMealsForDay(startOfDay, endOfDay)
    }
}
