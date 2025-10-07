package com.example.mafia.ui.screens.friends.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.mafia.ui.theme.Gold
import com.example.mafia.ui.theme.Grey
import com.example.mafia.ui.theme.LightGreen
import com.example.mafia.ui.theme.LightGrey
import com.example.mafia.ui.theme.PaleGold
import com.example.mafia.ui.theme.Typography
import com.example.mafia.util.customClick

@Composable
fun FriendCard(
    name: String,
    isOnline: Boolean,
    onFriendClick: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .background(
                color = Color(0xFF252525),
                shape = RoundedCornerShape(8.dp)
            )
            .border(
                width = 1.dp,
                color = if (isOnline) Gold.copy(alpha = 0.3f) else PaleGold.copy(alpha = 0.2f),
                shape = RoundedCornerShape(8.dp)
            )
            .customClick(onClick = { onFriendClick(-1) })
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(
                    color = if (isOnline) LightGreen else Grey,
                    shape = CircleShape
                )
        )

        Text(
            text = name,
            color = if (isOnline) PaleGold else LightGrey,
            style = Typography.labelMedium
        )
    }
}