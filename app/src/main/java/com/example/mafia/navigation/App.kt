package com.example.mafia.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mafia.ui.screens.chat.ChatScreen
import com.example.mafia.ui.screens.friends.FriendsViewModel
import com.example.mafia.ui.screens.login.LoginScreen
import com.example.mafia.ui.screens.menu.MenuScreen
import com.example.mafia.ui.screens.menu.components.BottomTab
import com.example.mafia.ui.screens.splash.SplashScreen
import com.example.mafia.ui.shared.NotificationCard
import kotlinx.coroutines.delay

@Composable
fun App() {
    val navController = rememberNavController()
    val friendsViewModel: FriendsViewModel = hiltViewModel()

    var currentNotification by remember { mutableStateOf<String?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = Screen.Splash
        ) {
            composable<Screen.Splash> {
                SplashScreen(
                    onNavigateToLogin = {
                        navController.navigate(Screen.Login) {
                            popUpTo<Screen.Splash> { inclusive = true }
                        }
                    },
                    onNavigateToMenu = {
                        navController.navigate(Screen.Menu) {
                            popUpTo<Screen.Splash> { inclusive = true }
                        }
                    }
                )
            }

            composable<Screen.Login> {
                LoginScreen(
                    onNavigateToMenu = {
                        navController.navigate(Screen.Menu) {
                            popUpTo<Screen.Login> { inclusive = true }
                        }
                    }
                )
            }

            composable<Screen.Menu> {
                MenuScreen(
                    onTabClick = { tab ->
                        when (tab) {
                            BottomTab.PLAY -> {}
                            BottomTab.CHAT -> navController.navigate(Screen.Chat)
                            BottomTab.HQ -> navController.navigate(Screen.HQ)
                            else -> {}
                        }
                    },
                    onCloseAppClick = {},
                    friendsViewModel = friendsViewModel
                )
            }

            composable<Screen.Chat> {
                ChatScreen(
                    onCloseClick = {
                        navController.navigateUp()
                    }
                )
            }
        }

        AnimatedVisibility(
            visible = currentNotification != null,
            enter = slideInHorizontally(
                initialOffsetX = { it },
                animationSpec = tween(300)
            ) + fadeIn(tween(300)),
            exit = slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(300)
            ) + fadeOut(tween(300)),
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(bottom = 16.dp)
        ) {
            NotificationCard(
                message = currentNotification ?: "",
                onDismiss = { currentNotification = null }
            )
        }
    }

    LaunchedEffect(Unit) {
        friendsViewModel.friendNotifications.collect { notification ->
            currentNotification = notification
        }
    }

    LaunchedEffect(currentNotification) {
        if (currentNotification != null) {
            delay(1500)
            currentNotification = null
        }
    }
}
