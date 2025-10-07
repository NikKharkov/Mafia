package com.example.mafia.ui.screens.menu.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mafia.ui.shared.MyButton
import com.example.mafia.ui.theme.Gold
import com.example.mafia.ui.theme.Typography
import com.example.mafia.util.customClick

@Composable
fun BottomBar(
    modifier: Modifier = Modifier,
    onTabClick: (BottomTab) -> Unit,
    onDialogOpen: (BottomTab) -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        BottomTab.entries.forEach { tab ->
            if (tab == BottomTab.PLAY) {
                MyButton(
                    onClick = { onTabClick(tab) },
                    text = tab.label,
                    modifier = Modifier.size(width = 160.dp, height = 56.dp)
                )
            } else {
                Column(
                    modifier = Modifier
                        .customClick(
                            onClick = {
                                when (tab) {
                                    BottomTab.CHAT, BottomTab.HQ, BottomTab.PLAY -> onTabClick(tab)
                                    else -> onDialogOpen(tab)
                                }
                            }
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        painter = painterResource(tab.icon),
                        contentDescription = tab.label,
                        tint = Color.Unspecified,
                        modifier = Modifier.size(56.dp)
                    )

                    Text(
                        text = tab.label,
                        style = Typography.labelSmall,
                        color = Gold
                    )
                }
            }
        }
    }
}
