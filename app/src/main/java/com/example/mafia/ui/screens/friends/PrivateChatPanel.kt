package com.example.mafia.ui.screens.friends

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.mafia.R
import com.example.mafia.ui.screens.friends.components.PrivateChatBubble
import com.example.mafia.ui.shared.ChatInputField
import com.example.mafia.ui.shared.TopBarWithBack
import com.example.mafia.ui.theme.Dark
import com.example.mafia.ui.theme.Gold

@Composable
fun PrivateChatPanel(
    chatId: Int,
    onCloseClick: () -> Unit,
    friendsViewModel: FriendsViewModel = hiltViewModel()
) {
    val chatMessages by friendsViewModel.privateChatHistory.collectAsState()
    val friends by friendsViewModel.friends.collectAsState()
    val friendName = friends.find { it.id == chatId }?.username ?: "Friend"
    val listState = rememberLazyListState()

    LaunchedEffect(chatId) {
        friendsViewModel.openChat(chatId)
    }

    LaunchedEffect(chatMessages.size) {
        if (chatMessages.isNotEmpty()) {
            listState.animateScrollToItem(chatMessages.size - 1)
        }
    }

    Scaffold(
        topBar = {
            TopBarWithBack(
                onCloseClick = onCloseClick,
                label = friendName,
                backIcon = R.drawable.ic_back
            )
        },
        bottomBar = {
            ChatInputField(onSendMessage = { text ->
                friendsViewModel.sendPrivateMessage(
                    chatId,
                    text
                )
            })
        },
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
            .padding(8.dp),
        containerColor = Color.Transparent
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            state = listState,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(chatMessages) { message ->
                PrivateChatBubble(
                    senderName = message.fromUsername,
                    messageText = message.message
                )
            }
        }
    }
}