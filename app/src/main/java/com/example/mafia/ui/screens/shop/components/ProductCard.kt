package com.example.mafia.ui.screens.shop.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mafia.R
import com.example.mafia.domain.models.ProductIds
import com.example.mafia.ui.theme.Dark
import com.example.mafia.ui.theme.Gold
import com.example.mafia.ui.theme.LightGrey
import com.example.mafia.ui.theme.Typography
import com.example.mafia.util.customClick

@Composable
fun ProductCard(
    modifier: Modifier = Modifier,
    productId: String,
    productName: String,
    productPrice: String,
    onProductClick: () -> Unit,
) {
    val productImage = when (productId) {
        ProductIds.COINS_100.productId -> painterResource(R.drawable.coins_small_pack)
        ProductIds.COINS_500.productId -> painterResource(R.drawable.coins_medium_pack)
        ProductIds.COINS_1000.productId -> painterResource(R.drawable.coins_big_pack)
        else -> painterResource(R.drawable.ic_coin)
    }

    HorizontalDivider(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        thickness = 2.dp,
        color = Gold
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .customClick(onClick = onProductClick)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Icon(
            painter = productImage,
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier.size(48.dp)
        )

        Text(
            text = productName,
            style = Typography.labelMedium,
            color = Gold
        )

        Text(
            text = productPrice,
            style = Typography.labelMedium,
            color = Gold
        )
    }

    HorizontalDivider(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        thickness = 2.dp,
        color = Gold
    )
}