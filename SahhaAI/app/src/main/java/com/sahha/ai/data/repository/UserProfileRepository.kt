package com.sahha.ai.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.sahha.ai.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_settings")

@Singleton
class UserProfileRepository @Inject constructor(
    private val context: Context
) {
    
    private val dataStore = context.dataStore
    
    val userProfile: Flow<UserProfile> = dataStore.data.map { preferences ->
        UserProfile(
            id = 1,
            name = preferences[KEY_NAME] ?: "",
            weight = preferences[KEY_WEIGHT] ?: 0.0,
            height = preferences[KEY_HEIGHT] ?: 0.0,
            targetCalories = preferences[KEY_TARGET_CALORIES] ?: 2000,
            age = preferences[KEY_AGE] ?: 30,
            gender = preferences[KEY_GENDER]?.let { Gender.valueOf(it) } ?: Gender.MALE
        )
    }
    
    suspend fun saveUserProfile(profile: UserProfile) {
        dataStore.edit { preferences ->
            preferences[KEY_NAME] = profile.name
            preferences[KEY_WEIGHT] = profile.weight
            preferences[KEY_HEIGHT] = profile.height
            preferences[KEY_TARGET_CALORIES] = profile.targetCalories
            preferences[KEY_AGE] = profile.age
            preferences[KEY_GENDER] = profile.gender.name
        }
    }
    
    companion object {
        val KEY_NAME = stringPreferencesKey("user_name")
        val KEY_WEIGHT = doublePreferencesKey("user_weight")
        val KEY_HEIGHT = doublePreferencesKey("user_height")
        val KEY_TARGET_CALORIES = intPreferencesKey("target_calories")
        val KEY_AGE = intPreferencesKey("user_age")
        val KEY_GENDER = stringPreferencesKey("user_gender")
    }
}

enum class Gender {
    MALE,
    FEMALE
}
