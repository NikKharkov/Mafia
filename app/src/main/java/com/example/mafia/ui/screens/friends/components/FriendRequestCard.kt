package com.example.mafia.ui.screens.friends.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.mafia.data.remote.dto.friends.FriendRequest
import com.example.mafia.ui.shared.MyButton
import com.example.mafia.ui.theme.Gold
import com.example.mafia.ui.theme.LightGrey
import com.example.mafia.ui.theme.PaleGold
import com.example.mafia.ui.theme.Typography

@Composable
fun FriendRequestCard(
    request: FriendRequest,
    onAccept: () -> Unit,
    onDecline: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(0xFF252525),
                shape = RoundedCornerShape(8.dp)
            )
            .border(
                width = 1.dp,
                color = Gold.copy(alpha = 0.3f),
                shape = RoundedCornerShape(8.dp)
            )
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = request.fromUsername,
            color = PaleGold,
            style = Typography.labelMedium
        )

        Text(
            text = "wants to be friends",
            color = LightGrey,
            style = Typography.bodySmall
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MyButton(
                text = "Accept",
                onClick = onAccept,
                modifier = Modifier
                    .weight(1f)
                    .height(32.dp)
            )

            MyButton(
                text = "Decline",
                onClick = onDecline,
                modifier = Modifier
                    .weight(1f)
                    .height(32.dp)
            )
        }
    }
}