package com.example.mafia.data.remote.repository.auth

import com.example.mafia.data.local.preferences.UserPreferences
import com.example.mafia.data.remote.api.MafiaApiService
import com.example.mafia.data.remote.dto.auth.AuthRequest
import com.example.mafia.domain.models.User
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val userPreferences: UserPreferences,
    private val mafiaApiService: MafiaApiService
) {
    suspend fun register(login: String, password: String): Result<User> {
        return try {
            val response = mafiaApiService.register(AuthRequest(login, password))
            if (response.success && response.token != null) {
                val user = User(
                    login = login,
                    token = response.token
                )
                userPreferences.saveUser(user)
                Timber.d("Registration successful")
                Result.success(user)
            } else {
                Result.failure(Exception(response.message))
            }

        } catch (e: Exception) {
            Timber.e(e, "Registration error")
            Result.failure(e)
        }
    }

    suspend fun login(login: String, password: String): Result<User> {
        return try {
            val response = mafiaApiService.login(AuthRequest(login, password))
            if (response.success && response.token != null) {
                val user = User(
                    login = login,
                    token = response.token
                )
                userPreferences.saveUser(user)
                Timber.d("Login successful")
                Result.success(user)
            } else {
                Result.failure(Exception(response.message))
            }

        } catch (e: Exception) {
            Timber.e(e, "Login error")
            Result.failure(e)
        }
    }

    suspend fun validateToken(): Result<Boolean> {
        return try {
            val response = mafiaApiService.validate()

            if (response.success) {
                Timber.d("Token is valid")
                Result.success(true)
            } else {
                Timber.d("Token is invalid")
                userPreferences.clearUser()
                Result.success(false)
            }
        } catch (e: Exception) {
            Timber.e(e,"Validation error")
            Result.failure(e)
        }
    }
}