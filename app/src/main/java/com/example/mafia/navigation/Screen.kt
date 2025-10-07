package com.example.mafia.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable
    data object Splash : Screen()

    @Serializable
    data object Login : Screen()

    @Serializable
    data object Menu : Screen()

    @Serializable
    data object Chat : Screen()

    @Serializable
    data object HQ : Screen()
}