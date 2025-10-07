package com.example.mafia.ui.screens.login.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.mafia.ui.screens.login.LoginUiState
import com.example.mafia.ui.shared.MyButton
import com.example.mafia.ui.shared.MyTextField
import com.example.mafia.ui.theme.DarkRed
import com.example.mafia.ui.theme.Gold
import com.example.mafia.ui.theme.Typography
import com.example.mafia.util.customClick

@Composable
fun LoginSection(
    modifier: Modifier = Modifier,
    onSignUpClick: () -> Unit,
    onLoginClick: () -> Unit,
    loginUiState: LoginUiState,
    onLoginChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit
) {
    val signUpText = buildAnnotatedString {
        withStyle(style = SpanStyle(color = Gold)) {
            append("New in town? ")
        }
        withStyle(style = SpanStyle(color = DarkRed)) {
            append("Join us")
        }
    }

    BoxWithConstraints {
        val fieldWidth = (maxWidth * 0.8f).coerceIn(240.dp, 450.dp)

        Column(
            modifier = modifier.fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterVertically)
        ) {
            Text(
                text = "Nickname",
                color = Gold,
                style = Typography.labelSmall
            )

            MyTextField(
                value = loginUiState.login,
                onValueChange = onLoginChange,
                placeHolderText = "Name yourself",
                modifier = Modifier.width(fieldWidth)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Password",
                color = Gold,
                style = Typography.labelSmall
            )

            MyTextField(
                value = loginUiState.password,
                onValueChange = onPasswordChange,
                placeHolderText = "Whisper your passphrase",
                modifier = Modifier.width(fieldWidth),
                visualTransformation = PasswordVisualTransformation()
            )

            Text(
                text = signUpText,
                style = Typography.labelSmall,
                modifier = Modifier.customClick(onClick = onSignUpClick)
            )

            Spacer(modifier = Modifier.height(8.dp))

            MyButton(
                onClick = onLoginClick,
                text = "Join the Family",
                modifier = Modifier.size(width = fieldWidth, height = 56.dp)
            )
        }
    }
}
