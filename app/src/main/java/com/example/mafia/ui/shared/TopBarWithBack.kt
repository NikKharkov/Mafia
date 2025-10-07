package com.example.mafia.ui.shared

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mafia.R
import com.example.mafia.ui.theme.PaleGold
import com.example.mafia.ui.theme.Typography
import com.example.mafia.util.customClick

@Composable
fun TopBarWithBack(
    modifier: Modifier = Modifier,
    onCloseClick: () -> Unit,
    label: String,
    @DrawableRes backIcon: Int = R.drawable.ic_close
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Icon(
            painter = painterResource(backIcon),
            contentDescription = "Close",
            tint = Color.Unspecified,
            modifier = Modifier
                .size(16.dp)
                .customClick(onCloseClick)
        )

        Text(
            text = label,
            color = PaleGold,
            style = Typography.labelMedium
        )

        Spacer(modifier = Modifier.size(16.dp))
    }
}