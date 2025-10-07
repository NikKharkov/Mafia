package com.example.mafia.ui.shared

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mafia.R
import com.example.mafia.ui.theme.Dark
import com.example.mafia.ui.theme.Gold
import com.example.mafia.ui.theme.Typography
import com.example.mafia.util.customClick

@Composable
fun NotificationCard(
    message: String,
    onDismiss: () -> Unit
) {
    Box(
        modifier = Modifier
            .widthIn(max = 300.dp)
            .heightIn(min = 60.dp)
            .background(
                color = Dark.copy(alpha = 0.95f),
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = 1.dp,
                color = Gold,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp)
    ) {
        Text(
            text = message,
            style = Typography.labelSmall,
            color = Gold,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.CenterStart)
                .padding(end = 24.dp)
        )

        Icon(
            painter = painterResource(R.drawable.ic_close),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier
                .size(20.dp)
                .align(Alignment.TopEnd)
                .customClick(onClick = onDismiss)
        )
    }
}