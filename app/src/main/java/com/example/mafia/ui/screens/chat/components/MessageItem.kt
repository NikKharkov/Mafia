package com.example.mafia.ui.screens.chat.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.mafia.ui.theme.Gold
import com.example.mafia.ui.theme.Typography

@Composable
fun MessageItem(
    modifier: Modifier = Modifier,
    senderName: String,
    messageText: String
) {
    Text(
        text = "$senderName:  $messageText",
        style = Typography.labelSmall,
        maxLines = 3,
        overflow = TextOverflow.Ellipsis,
        color = Gold,
        textAlign = TextAlign.Start,
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
    )
}