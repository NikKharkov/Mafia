package com.example.mafia.ui.screens.friends

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mafia.data.remote.dto.friends.Friend
import com.example.mafia.data.remote.dto.friends.FriendRequest
import com.example.mafia.ui.screens.friends.components.FriendsTab
import com.example.mafia.ui.screens.friends.components.FriendsContent
import com.example.mafia.ui.screens.friends.components.FriendsTabRow
import com.example.mafia.ui.screens.friends.components.RequestsContent
import com.example.mafia.ui.shared.TopBarWithBack
import com.example.mafia.ui.theme.Dark
import com.example.mafia.ui.theme.Gold

@Composable
fun FriendsPanel(
    onCloseClick: () -> Unit,
    onAddClick: () -> Unit,
    onFriendClick: (Int) -> Unit,
    onRequestAccept: (Int) -> Unit,
    onRequestDecline: (Int) -> Unit,
    friends: List<Friend>,
    friendRequests: List<FriendRequest>
) {
    var currentTab by remember { mutableStateOf(FriendsTab.FRIENDS) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = Dark,
                shape = RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp)
            )
            .border(
                width = 2.dp,
                color = Gold,
                shape = RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp)
            )
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TopBarWithBack(
            onCloseClick = onCloseClick,
            label = currentTab.label
        )

        FriendsTabRow(
            currentTab = currentTab,
            onTabClick = { currentTab = it }
        )

        when (currentTab) {
            FriendsTab.FRIENDS -> {
                FriendsContent(
                    friends = friends,
                    onFriendClick = onFriendClick,
                    onAddClick = onAddClick
                )
            }
            FriendsTab.REQUESTS -> {
                RequestsContent(
                    requests = friendRequests,
                    onAccept = onRequestAccept,
                    onDecline = onRequestDecline
                )
            }
        }
    }
}