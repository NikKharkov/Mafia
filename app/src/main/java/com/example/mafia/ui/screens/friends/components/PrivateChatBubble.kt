package com.example.mafia.ui.screens.friends.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.mafia.ui.theme.Gold
import com.example.mafia.ui.theme.Typography

@Composable
fun PrivateChatBubble(
    modifier: Modifier = Modifier,
    senderName: String,
    messageText: String
) {
    Column(
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = senderName,
            style = Typography.labelSmall,
            color = Gold
        )

        Text(
            text = messageText,
            style = Typography.labelSmall,
            maxLines = 5,
            overflow = TextOverflow.Ellipsis,
            color = Gold,
            textAlign = TextAlign.Start,
            modifier = modifier
                .fillMaxWidth()
        )
    }
}