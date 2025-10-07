package com.example.mafia.ui.screens.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.mafia.R
import com.example.mafia.data.remote.dto.chat.ChatMessage
import com.example.mafia.ui.shared.ChatInputField
import com.example.mafia.ui.screens.chat.components.ChatTopBar
import com.example.mafia.ui.screens.chat.components.MessageItem
import com.example.mafia.ui.shared.Wallpapers

@Composable
fun ChatScreen(
    onCloseClick: () -> Unit,
    chatViewModel: ChatViewModel = hiltViewModel()
) {
    val chatMessages by chatViewModel.chatMessages.collectAsState()

    ChatScreenComponents(
        chatMessages = chatMessages,
        onCloseClick = onCloseClick,
        onSendMessage = { text ->
            chatViewModel.sendMessage(text)
        }
    )
}

@Composable
private fun ChatScreenComponents(
    chatMessages: List<ChatMessage>,
    onCloseClick: () -> Unit,
    onSendMessage: (String) -> Unit
) {
    val listState = rememberLazyListState()

    LaunchedEffect(chatMessages.size) {
        if (chatMessages.isNotEmpty()) {
            val wasAtBottom =
                listState.firstVisibleItemIndex + listState.layoutInfo.visibleItemsInfo.size >= chatMessages.size - 2

            if (wasAtBottom) {
                listState.animateScrollToItem(chatMessages.size - 1)
            }
        }
    }

    Wallpapers(backgroundImage = painterResource(R.drawable.chat_background))

    Scaffold(
        topBar = {
            ChatTopBar(onCloseClick = onCloseClick)
        },
        bottomBar = {
            ChatInputField(onSendMessage = onSendMessage)
        },
        containerColor = Color.Transparent,
        modifier = Modifier.padding(horizontal = 32.dp, vertical = 8.dp)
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
                MessageItem(
                    senderName = message.username,
                    messageText = message.message
                )
            }
        }
    }
}