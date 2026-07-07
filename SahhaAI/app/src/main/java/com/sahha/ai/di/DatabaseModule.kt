package com.sahha.ai.di

import android.content.Context
import androidx.room.Room
import com.sahha.ai.data.dao.MealDao
import com.sahha.ai.data.dao.UserProfileDao
import com.sahha.ai.data.database.SahhaDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): SahhaDatabase {
        return Room.databaseBuilder(
            context,
            SahhaDatabase::class.java,
            SahhaDatabase.DATABASE_NAME
        ).build()
    }
    
    @Provides
    @Singleton
    fun provideMealDao(database: SahhaDatabase): MealDao {
        return database.mealDao()
    }
    
    @Provides
    @Singleton
    fun provideUserProfileDao(database: SahhaDatabase): UserProfileDao {
        return database.userProfileDao()
    }
}
