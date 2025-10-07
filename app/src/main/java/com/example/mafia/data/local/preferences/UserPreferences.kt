package com.example.mafia.data.local.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.mafia.domain.models.User
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

val Context.dataStore: DataStore<Preferences> by preferencesDataStore("user_prefs")

class UserPreferences @Inject constructor(@ApplicationContext private val context: Context) {

    suspend fun getUser(): User? {
        return context.dataStore.data.map { prefs ->
            val login = prefs[USER_LOGIN_KEY]
            val token = prefs[USER_AUTH_TOKEN]

            if (login != null && token != null) {
                User(login = login, token = token)
            } else null
        }.first()
    }

    suspend fun saveUser(user: User) {
        context.dataStore.edit { prefs ->
            prefs[USER_LOGIN_KEY] = user.login
            prefs[USER_AUTH_TOKEN] = user.token
        }
    }

    suspend fun getAuthToken(): String? {
        return context.dataStore.data.map { prefs ->
            prefs[USER_AUTH_TOKEN]
        }.first()
    }

    suspend fun clearUser() {
        context.dataStore.edit { prefs ->
            prefs.clear()
        }
    }

    companion object {
        private val USER_LOGIN_KEY = stringPreferencesKey("user_login")
        private val USER_AUTH_TOKEN = stringPreferencesKey("auth_token")
    }
}