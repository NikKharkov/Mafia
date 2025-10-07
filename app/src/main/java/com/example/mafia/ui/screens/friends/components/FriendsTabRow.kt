package com.example.mafia.ui.screens.friends.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.mafia.ui.theme.Gold
import com.example.mafia.ui.theme.PaleGold
import com.example.mafia.ui.theme.Typography
import com.example.mafia.util.customClick

@Composable
fun FriendsTabRow(
    currentTab: FriendsTab,
    onTabClick: (FriendsTab) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FriendsTab.entries.forEach { tab ->
            val isSelected = currentTab == tab

            Row(
                modifier = Modifier
                    .weight(1f)
                    .background(
                        color = if (isSelected) Gold.copy(alpha = 0.2f) else Color.Transparent,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .border(
                        width = 1.dp,
                        color = if (isSelected) Gold else PaleGold.copy(alpha = 0.3f),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .customClick(onClick = { onTabClick(tab) })
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = tab.label,
                    color = if (isSelected) Gold else PaleGold,
                    style = Typography.labelMedium
                )
            }
        }
    }
}