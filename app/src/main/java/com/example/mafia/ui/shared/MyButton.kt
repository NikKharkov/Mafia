package com.example.mafia.ui.shared

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.mafia.ui.theme.Gold
import com.example.mafia.ui.theme.Typography
import com.example.mafia.util.customClick

@Composable
fun MyButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    text: String,
    enabled: Boolean = true
) {
    Box(
        modifier = modifier
            .customClick(onClick = onClick, enabled = enabled)
            .clip(RoundedCornerShape(8.dp))
            .background(color = Color.Black, shape = RoundedCornerShape(8.dp))
            .border(color = Gold, shape = RoundedCornerShape(8.dp), width = 1.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = Typography.labelSmall,
            color = Gold
        )
    }
}