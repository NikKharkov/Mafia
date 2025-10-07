package com.example.mafia.ui.screens.login.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.EaseIn
import androidx.compose.animation.core.EaseInOut
import androidx.compose.animation.core.EaseOut
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.example.mafia.ui.screens.login.LoginUiState

@Composable
fun ChainPullTransition(
    isRegistration: Boolean,
    onToggle: () -> Unit,
    onRegisterClick: () -> Unit,
    onLoginClick: () -> Unit,
    loginUiState: LoginUiState,
    onLoginChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit
) {
    val transition = updateTransition(
        targetState = isRegistration,
        label = "chain_pull_transition"
    )

    val slideOffset by transition.animateDp(
        label = "chainPull",
        transitionSpec = {
            keyframes {
                durationMillis = 800
                0.dp at 0 using EaseOut
                if (targetState) (-50).dp else 50.dp at 150 using EaseInOut
                if (targetState) (-20).dp else 20.dp at 300 using EaseOut
                if (targetState) (-35).dp else 35.dp at 450 using EaseInOut
                0.dp at 800 using EaseOut
            }
        }
    ) {
        it
        0.dp
    }

    val verticalSway by transition.animateFloat(
        label = "verticalSway",
        transitionSpec = {
            keyframes {
                durationMillis = 800
                0f at 0
                -8f at 150
                4f at 300
                -2f at 450
                0f at 800
            }
        }
    ) {
        it
        0f
    }

    val rotation by transition.animateFloat(
        label = "chainRotation",
        transitionSpec = {
            keyframes {
                durationMillis = 800
                0f at 0
                if (targetState) -2f else 2f at 150
                if (targetState) 1f else -1f at 300
                0f at 600
            }
        }
    ) {
        it
        0f
    }

    Box(
        modifier = Modifier
            .graphicsLayer {
                translationX = slideOffset.toPx()
                translationY = verticalSway
                rotationZ = rotation
            }
    ) {
        AnimatedContent(
            targetState = isRegistration,
            transitionSpec = {
                slideInHorizontally(
                    initialOffsetX = { width ->
                        if (targetState) width else -width
                    },
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow
                    )
                ) + fadeIn(
                    animationSpec = tween(400, delayMillis = 200)
                ) togetherWith slideOutHorizontally(
                    targetOffsetX = { width ->
                        if (targetState) -width else width
                    },
                    animationSpec = tween(600, easing = EaseIn)
                ) + fadeOut(
                    animationSpec = tween(400)
                )
            },
            label = "chain_content_change"
        ) { showRegistration ->
            if (showRegistration) {
                RegistrationSection(
                    onSignInClick = onToggle,
                    onRegisterClick = onRegisterClick,
                    loginUiState = loginUiState,
                    onLoginChange = onLoginChange,
                    onPasswordChange = onPasswordChange
                )
            } else {
                LoginSection(
                    onSignUpClick = onToggle,
                    onLoginClick = onLoginClick,
                    loginUiState = loginUiState,
                    onLoginChange = onLoginChange,
                    onPasswordChange = onPasswordChange
                )
            }
        }
    }
}