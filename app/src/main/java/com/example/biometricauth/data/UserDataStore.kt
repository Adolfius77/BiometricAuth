package com.example.biometricauth.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

class UserDataStore(private val context: Context) {

    companion object {
        val BIOMETRIC_ENABLED_KEY = booleanPreferencesKey("is_biometric_enabled")
        val SAVED_USER_KEY = stringPreferencesKey("saved_user")
        val SAVED_PASSWORD_KEY = stringPreferencesKey("saved_password")
        val IS_LOGGED_IN_KEY = booleanPreferencesKey("is_logged_in")
    }

    val isBiometricEnabled: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[BIOMETRIC_ENABLED_KEY] ?: false
    }

    val savedUser: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[SAVED_USER_KEY] ?: ""
    }

    val savedPassword: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[SAVED_PASSWORD_KEY] ?: ""
    }

    val isLoggedIn: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[IS_LOGGED_IN_KEY] ?: false
    }

    suspend fun saveUserCredentials(user: String, pass: String) {
        context.dataStore.edit { preferences ->
            preferences[SAVED_USER_KEY] = user
            preferences[SAVED_PASSWORD_KEY] = pass
        }
    }

    suspend fun setBiometricEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[BIOMETRIC_ENABLED_KEY] = enabled
        }
    }

    suspend fun setLoggedIn(loggedIn: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[IS_LOGGED_IN_KEY] = loggedIn
        }
    }

    suspend fun logout(isBiometricEnabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[IS_LOGGED_IN_KEY] = false
            if (!isBiometricEnabled) {
                preferences.remove(SAVED_USER_KEY)
                preferences.remove(SAVED_PASSWORD_KEY)
                preferences.remove(BIOMETRIC_ENABLED_KEY)
            }
        }
    }
}
