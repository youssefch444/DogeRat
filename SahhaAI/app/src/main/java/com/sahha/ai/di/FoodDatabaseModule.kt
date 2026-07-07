package com.sahha.ai.di

import android.content.Context
import com.sahha.ai.domain.model.FoodCategory
import com.sahha.ai.domain.model.FoodItem
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FoodDatabaseModule {
    
    @Provides
    @Singleton
    fun provideArabFoodDatabase(): Map<String, FoodItem> {
        return arabFoods.associateBy { it.id }
    }
    
    companion object {
        private val arabFoods = listOf(
            // Moroccan Foods
            FoodItem(
                id = "moroccan_couscous",
                name = "Couscous",
                nameArabic = "كسكس",
                calories = 450,
                protein = 12.0,
                carbs = 78.0,
                fat = 8.0,
                category = FoodCategory.MOROCCAN
            ),
            FoodItem(
                id = "moroccan_tajine",
                name = "Tajine",
                nameArabic = "طاجين",
                calories = 380,
                protein = 25.0,
                carbs = 15.0,
                fat = 22.0,
                category = FoodCategory.MOROCCAN
            ),
            FoodItem(
                id = "moroccan_harira",
                name = "Harira",
                nameArabic = "حريرة",
                calories = 180,
                protein = 8.0,
                carbs = 28.0,
                fat = 5.0,
                category = FoodCategory.MOROCCAN
            ),
            FoodItem(
                id = "moroccan_msemen",
                name = "Msemen",
                nameArabic = "مسمن",
                calories = 220,
                protein = 5.0,
                carbs = 30.0,
                fat = 9.0,
                category = FoodCategory.MOROCCAN
            ),
            FoodItem(
                id = "moroccan_baghrir",
                name = "Baghrir",
                nameArabic = "بغرير",
                calories = 160,
                protein = 4.0,
                carbs = 32.0,
                fat = 2.0,
                category = FoodCategory.MOROCCAN
            ),
            FoodItem(
                id = "moroccan_chebakia",
                name = "Chebakia",
                nameArabic = "شبكية",
                calories = 280,
                protein = 4.0,
                carbs = 38.0,
                fat = 14.0,
                category = FoodCategory.MOROCCAN
            ),
            FoodItem(
                id = "moroccan_pastilla",
                name = "Pastilla",
                nameArabic = "باستيلا",
                calories = 420,
                protein = 18.0,
                carbs = 35.0,
                fat = 24.0,
                category = FoodCategory.MOROCCAN
            ),
            
            // Arab Foods
            FoodItem(
                id = "arab_shawarma",
                name = "Shawarma",
                nameArabic = "شاورما",
                calories = 520,
                protein = 28.0,
                carbs = 45.0,
                fat = 25.0,
                category = FoodCategory.ARAB
            ),
            FoodItem(
                id = "arab_kabsa",
                name = "Kabsa",
                nameArabic = "كبسة",
                calories = 480,
                protein = 30.0,
                carbs = 55.0,
                fat = 15.0,
                category = FoodCategory.ARAB
            ),
            FoodItem(
                id = "arab_mansaf",
                name = "Mansaf",
                nameArabic = "منسف",
                calories = 650,
                protein = 35.0,
                carbs = 48.0,
                fat = 38.0,
                category = FoodCategory.ARAB
            ),
            FoodItem(
                id = "arab_falafel",
                name = "Falafel",
                nameArabic = "فلافل",
                calories = 320,
                protein = 12.0,
                carbs = 35.0,
                fat = 16.0,
                category = FoodCategory.ARAB
            ),
            FoodItem(
                id = "arab_hummus",
                name = "Hummus",
                nameArabic = "حمص",
                calories = 250,
                protein = 10.0,
                carbs = 22.0,
                fat = 14.0,
                category = FoodCategory.ARAB
            ),
            FoodItem(
                id = "arab_kunafa",
                name = "Kunafa",
                nameArabic = "كنافة",
                calories = 380,
                protein = 8.0,
                carbs = 52.0,
                fat = 18.0,
                category = FoodCategory.ARAB
            )
        )
    }
}
