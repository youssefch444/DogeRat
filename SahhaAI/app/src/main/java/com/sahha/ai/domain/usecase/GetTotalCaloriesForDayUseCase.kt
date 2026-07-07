package com.sahha.ai.domain.usecase

import com.sahha.ai.data.repository.MealRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTotalCaloriesForDayUseCase @Inject constructor(
    private val mealRepository: MealRepository
) {
    
    operator fun invoke(startOfDay: Long, endOfDay: Long): Flow<Int> {
        return mealRepository.getTotalCaloriesForDay(startOfDay, endOfDay)
    }
}
