package com.example.mafia.ui.screens.menu.components

import com.example.mafia.R

enum class BottomTab(
    val label: String,
    val icon: Int
) {
    SHOP(
        label = "Shop",
        icon = R.drawable.ic_shop
    ),
    WARDROBE(
        label = "Wardrobe",
        icon = R.drawable.ic_wardrobe
    ),
    TOP(
        label = "Top",
        icon = R.drawable.ic_top
    ),
    FRIENDS(
        label = "Friends",
        icon = R.drawable.ic_friends
    ),
    HQ(
        label = "HQ",
        icon = R.drawable.ic_hq
    ),
    CHAT(
        label = "Chat",
        icon = R.drawable.ic_chat
    ),
    PLAY(
        label = "Play",
        icon = 0
    )
}