package com.example.mafia.ui.screens.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.mafia.R
import com.example.mafia.services.audio.AudioViewModel
import com.example.mafia.ui.screens.login.components.ChainPullTransition
import com.example.mafia.ui.screens.login.components.CustomSnackbar
import com.example.mafia.ui.shared.AppLogo
import com.example.mafia.ui.shared.LoadingIndicator
import com.example.mafia.ui.shared.Wallpapers
import com.example.mafia.util.MultiDevicePreview

@Composable
fun LoginScreen(
    loginViewModel: LoginViewModel = hiltViewModel(),
    audioViewModel: AudioViewModel = hiltViewModel(),
    onNavigateToMenu: () -> Unit
) {
    val loginUiState by loginViewModel.loginState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(loginUiState.validationError) {
        loginUiState.validationError?.let { error ->
            snackbarHostState.showSnackbar(
                message = error,
                duration = SnackbarDuration.Short
            )
            loginViewModel.clearValidationError()
        }
    }

    LaunchedEffect(loginUiState.errorMessage) {
        loginUiState.errorMessage?.let { error ->
            snackbarHostState.showSnackbar(
                message = error,
                duration = SnackbarDuration.Short
            )
            loginViewModel.clearError()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LoginScreenComponents(
            loginUiState = loginUiState,
            onRegisterClick = { loginViewModel.register(onNavigateToMenu) },
            onLoginClick = { loginViewModel.login(onNavigateToMenu) },
            onLoginChange = loginViewModel::updateLogin,
            onPasswordChange = loginViewModel::updatePassword,
            playSound = { soundResId ->
                audioViewModel.playSound(soundResId)
            }
        )

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp)
        ) { snackbarData ->
            CustomSnackbar(
                snackbarData = snackbarData,
                modifier = Modifier.height(40.dp)
            )
        }
    }
}

@Composable
private fun LoginScreenComponents(
    loginUiState: LoginUiState,
    onRegisterClick: () -> Unit,
    onLoginClick: () -> Unit,
    onLoginChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    playSound: (Int) -> Unit
) {
    var isRegistration by remember { mutableStateOf(false) }

    Wallpapers(backgroundImage = painterResource(R.drawable.main_background))

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        AppLogo()

        ChainPullTransition(
            isRegistration = isRegistration,
            onToggle = {
                playSound(R.raw.chain_sound)
                isRegistration = !isRegistration
            },
            onLoginClick = onLoginClick,
            onRegisterClick = onRegisterClick,
            loginUiState = loginUiState,
            onLoginChange = onLoginChange,
            onPasswordChange = onPasswordChange
        )
    }

    if (loginUiState.isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            LoadingIndicator()
        }
    }
}

@MultiDevicePreview
@Composable
private fun LoginScreenPreview() {
    LoginScreenComponents(
        loginUiState = LoginUiState(),
        onLoginClick = {},
        onRegisterClick = {},
        onLoginChange = {},
        onPasswordChange = {},
        playSound = {}
    )
}