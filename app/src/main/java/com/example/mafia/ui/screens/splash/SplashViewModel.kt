package com.example.mafia.ui.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mafia.data.local.preferences.UserPreferences
import com.example.mafia.data.remote.repository.auth.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val userPreferences: UserPreferences
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Loading)
    val authState = _authState.asStateFlow()

    init {
        validateUserToken()
    }

    private fun validateUserToken() {
        viewModelScope.launch {
            try {
                val savedUser = userPreferences.getUser()

                if (savedUser?.token.isNullOrEmpty()) {
                    _authState.value = AuthState.Unauthenticated
                    return@launch
                }

                val result = authRepository.validateToken()

                result.fold(
                    onSuccess = { isValid ->
                        _authState.value = if (isValid) {
                            Timber.d("User successfully authenticated")
                            AuthState.Authenticated
                        } else {
                            Timber.d("User isn't authenticated")
                            AuthState.Unauthenticated
                        }
                    },
                    onFailure = {
                        Timber.d("Token isn't valid")
                        _authState.value = AuthState.Unauthenticated
                    }
                )

            } catch (e: Exception) {
                Timber.d("Validation error")
                _authState.value = AuthState.Unauthenticated
            }
        }
    }
}