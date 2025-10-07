package com.example.mafia.ui.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mafia.R
import com.example.mafia.data.remote.repository.auth.AuthRepository
import com.example.mafia.services.audio.AudioManager
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val audioManager: AudioManager
) : ViewModel() {
    private val _loginUiState = MutableStateFlow(LoginUiState())
    val loginState = _loginUiState.asStateFlow()

    fun updateLogin(login: String) {
        _loginUiState.value = _loginUiState.value.copy(
            login = login,
            validationError = null
        )
    }

    fun updatePassword(password: String) {
        _loginUiState.value = _loginUiState.value.copy(
            password = password,
            validationError = null
        )
    }

    fun register(onSuccessfulRegistration: () -> Unit) {
        if (!validateForm()) return

        viewModelScope.launch {
            _loginUiState.value = _loginUiState.value.copy(isLoading = true)

            val currentState = _loginUiState.value
            val result = authRepository.register(currentState.login, currentState.password)

            result.fold(
                onSuccess = { user ->
                    _loginUiState.value = _loginUiState.value.copy(
                        isLoading = false,
                        isLoginSuccessful = true
                    )
                    audioManager.playSound(R.raw.door_opens)
                    onSuccessfulRegistration()
                },
                onFailure = { error ->
                    _loginUiState.value = _loginUiState.value.copy(
                        isLoading = false,
                        errorMessage = error.message
                    )
                }
            )
        }
    }

    fun login(onSuccessfulLogin: () -> Unit) {
        if (!validateForm()) return

        viewModelScope.launch {
            _loginUiState.value = _loginUiState.value.copy(isLoading = true)

            val currentState = _loginUiState.value
            val result = authRepository.login(currentState.login, currentState.password)

            result.fold(
                onSuccess = { user ->
                    _loginUiState.value = _loginUiState.value.copy(
                        isLoading = false,
                        isLoginSuccessful = true
                    )
                    audioManager.playSound(R.raw.door_opens)
                    onSuccessfulLogin()
                },
                onFailure = { error ->
                    _loginUiState.value = _loginUiState.value.copy(
                        isLoading = false,
                        errorMessage = error.message
                    )
                }
            )
        }
    }

    private fun validateForm(): Boolean {
        val currentState = _loginUiState.value

        when {
            currentState.login.length < 3 || currentState.login.isBlank() -> {
                _loginUiState.value = currentState.copy(
                    validationError = "Nickname must be at least 3 symbols"
                )
                return false
            }
            currentState.password.length < 6 || currentState.password.isBlank() -> {
                _loginUiState.value = currentState.copy(
                    validationError = "Password must be at least 6 symbols"
                )
                return false
            }
            else -> return true
        }
    }

    fun clearValidationError() {
        _loginUiState.value = _loginUiState.value.copy(validationError = null)
    }

    fun clearError() {
        _loginUiState.value = _loginUiState.value.copy(errorMessage = null)
    }
}