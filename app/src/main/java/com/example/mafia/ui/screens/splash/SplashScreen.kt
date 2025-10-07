package com.example.mafia.ui.screens.splash

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.mafia.R
import com.example.mafia.ui.shared.AppLogo
import com.example.mafia.ui.shared.LoadingIndicator
import com.example.mafia.ui.shared.Wallpapers
import com.example.mafia.util.MultiDevicePreview
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onNavigateToLogin: () -> Unit,
    onNavigateToMenu: () -> Unit,
    splashViewModel: SplashViewModel = hiltViewModel()
) {
    val authState by splashViewModel.authState.collectAsState()

    SplashScreenComponents(
        authState = authState,
        onNavigateToLogin = onNavigateToLogin,
        onNavigateToMenu = onNavigateToMenu
    )
}

@Composable
private fun SplashScreenComponents(
    authState: AuthState,
    onNavigateToLogin: () -> Unit,
    onNavigateToMenu: () -> Unit
) {
    LaunchedEffect(authState) {
        delay(2000)
        when (authState) {
            AuthState.Authenticated -> onNavigateToMenu()
            AuthState.Unauthenticated -> onNavigateToLogin()
            AuthState.Loading -> {}
        }
    }

    Wallpapers(backgroundImage = painterResource(R.drawable.splash_background))

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        AppLogo(modifier = Modifier.align(Alignment.TopCenter))

        LoadingIndicator(modifier = Modifier.align(Alignment.BottomCenter))
    }
}

@MultiDevicePreview
@Composable
private fun SplashScreenPreview() {
    SplashScreenComponents(
        authState = AuthState.Loading,
        onNavigateToLogin = {},
        onNavigateToMenu = {}
    )
}