package com.example.mafia.ui.screens.shop.components

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mafia.R
import com.revenuecat.purchases.models.StoreProduct

@Composable
fun ShopContent(
    modifier: Modifier = Modifier,
    products: List<StoreProduct>,
    onCardClick: (Activity, StoreProduct) -> Unit
) {
    val context = LocalContext.current

    Box(
        modifier = modifier
            .fillMaxWidth(0.9f)
            .wrapContentHeight()
    ) {
        Image(
            painter = painterResource(R.drawable.shop_frame),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.matchParentSize()
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(40.dp),
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(products) { product ->
                ProductCard(
                    productId = product.id,
                    productName = product.name,
                    productPrice = product.price.formatted,
                    onProductClick = { onCardClick(context as Activity, product) }
                )
            }
        }
    }
}