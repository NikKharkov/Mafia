package com.example.mafia.ui.screens.menu.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.mafia.R
import com.example.mafia.domain.models.RoleUiModel
import com.example.mafia.ui.theme.Gold
import com.example.mafia.ui.theme.Typography
import com.example.mafia.util.customClick

@Composable
fun RoleImageCarousel(
    roles: List<RoleUiModel>,
    currentIndex: Int,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints {
        val screenWidth = maxWidth

        val imageWidth = when {
            screenWidth < 360.dp -> (screenWidth * 0.20f).coerceIn(100.dp, 140.dp)
            screenWidth < 600.dp -> (screenWidth * 0.18f).coerceIn(130.dp, 160.dp)
            screenWidth < 900.dp -> (screenWidth * 0.16f).coerceIn(140.dp, 180.dp)
            else -> (screenWidth * 0.14f).coerceIn(160.dp, 200.dp)
        }

        val imageHeight = imageWidth * 1.5f

        val spacing = when {
            screenWidth < 360.dp -> 6.dp
            screenWidth < 600.dp -> 8.dp
            else -> 12.dp
        }

        val arrowSize = when {
            screenWidth < 360.dp -> 14.dp
            screenWidth < 600.dp -> 16.dp
            else -> 20.dp
        }

        val arrowHeight = arrowSize * 2f

        Column(
            modifier = modifier.width(imageWidth),
            verticalArrangement = Arrangement.spacedBy(spacing)
        ) {
            if (roles.isNotEmpty()) {
                Box {
                    AsyncImage(
                        model = roles[currentIndex].imageUrl,
                        contentDescription = null,
                        modifier = Modifier
                            .width(imageWidth)
                            .height(imageHeight),
                        contentScale = ContentScale.FillBounds
                    )

                    Text(
                        text = roles[currentIndex].title,
                        style = Typography.labelMedium,
                        color = Gold,
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 8.dp),
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                Box(
                    modifier = Modifier
                        .width(imageWidth)
                        .height(imageHeight)
                        .background(
                            Color.Gray.copy(alpha = 0.3f),
                            RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Loading...",
                        color = Color.White,
                        style = Typography.labelMedium
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_backward),
                    contentDescription = "Previous",
                    tint = if (roles.isNotEmpty()) Color.Unspecified else Color.Gray,
                    modifier = Modifier
                        .size(width = arrowSize, height = arrowHeight)
                        .customClick(
                            enabled = roles.isNotEmpty(),
                            onClick = onPreviousClick
                        )
                )

                Icon(
                    painter = painterResource(R.drawable.ic_arrow_forward),
                    contentDescription = "Next",
                    tint = if (roles.isNotEmpty()) Color.Unspecified else Color.Gray,
                    modifier = Modifier
                        .size(width = arrowSize, height = arrowHeight)
                        .customClick(
                            enabled = roles.isNotEmpty(),
                            onClick = onNextClick
                        )
                )
            }
        }
    }
}