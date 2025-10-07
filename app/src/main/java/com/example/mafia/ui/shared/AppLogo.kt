package com.example.mafia.ui.shared

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mafia.R
import com.example.mafia.ui.theme.DarkRed
import com.example.mafia.ui.theme.Typography

@Composable
fun AppLogo(modifier: Modifier = Modifier) {
    BoxWithConstraints {
        val logoWidth = (maxWidth * 0.5f).coerceIn(300.dp, 600.dp)
        val logoHeight = (maxHeight * 0.5f).coerceIn(125.dp, 250.dp)

        Column(
            modifier = modifier.fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.app_logo),
                contentDescription = "Silent Night: Mafia Tales",
                modifier = Modifier.size(width = logoWidth, height = logoHeight)
            )

            Text(
                text = "Every night is deadly",
                style = Typography.labelMedium,
                color = DarkRed
            )
        }
    }
}