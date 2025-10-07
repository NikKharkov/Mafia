package com.example.mafia.ui.screens.friends.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mafia.data.remote.dto.friends.Friend
import com.example.mafia.data.remote.dto.friends.FriendRequest
import com.example.mafia.ui.theme.LightGrey
import com.example.mafia.ui.theme.PaleGold
import com.example.mafia.ui.theme.Typography
import com.example.mafia.util.customClick

@Composable
fun FriendsContent(
    friends: List<Friend>,
    onFriendClick: (Int) -> Unit,
    onAddClick: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(friends) { friend ->
            FriendCard(
                name = friend.username,
                isOnline = friend.isOnline,
                onFriendClick = { onFriendClick(friend.id) }
            )
        }

        item {
            Text(
                text = "+ Add a friend",
                color = PaleGold,
                style = Typography.labelMedium,
                modifier = Modifier.customClick(onClick = onAddClick)
            )
        }
    }
}

@Composable
fun RequestsContent(
    requests: List<FriendRequest>,
    onAccept: (Int) -> Unit,
    onDecline: (Int) -> Unit
) {
    if (requests.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No friend requests",
                color = LightGrey,
                style = Typography.labelMedium
            )
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(requests) { request ->
                FriendRequestCard(
                    request = request,
                    onAccept = { onAccept(request.id) },
                    onDecline = { onDecline(request.id) }
                )
            }
        }
    }
}