package com.example.mafia.ui.screens.shop

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.mafia.R
import com.example.mafia.ui.screens.shop.components.ShopContent
import com.example.mafia.util.customClick

@Composable
fun ShopScreen(
    onCloseClick: () -> Unit,
    shopViewModel: ShopViewModel = hiltViewModel()
) {
    val products by shopViewModel.products.collectAsState()

    BackHandler { onCloseClick() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_close),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier
                .size(24.dp)
                .align(Alignment.TopEnd)
                .customClick(onClick = onCloseClick)
        )

        ShopContent(
            products = products,
            onCardClick = { activity, product ->
                shopViewModel.buyCoins(activity,product)
            },
            modifier = Modifier.align(Alignment.TopCenter)
        )
    }
}
