package com.example.mafia.ui.screens.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mafia.data.remote.dto.chat.ChatMessage
import com.example.mafia.data.remote.repository.chat.ChatRepository
import com.example.mafia.domain.events.SocketEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatRepository: ChatRepository
) : ViewModel() {
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatMessages = _chatMessages.asStateFlow()

    init {
        connectToChat()
        observeSocketEvents()
    }

    private fun observeSocketEvents() {
        viewModelScope.launch {
            chatRepository.socketEvent.collect { event ->
                when(event) {
                    is SocketEvent.Closed -> {
                        disconnectFromChat()
                    }
                    is SocketEvent.Error -> {
                        Timber.e("Socket error: ${event.message}")
                    }
                    is SocketEvent.Message -> {
                        _chatMessages.value = _chatMessages.value + event.message
                    }
                    is SocketEvent.Open -> {
                        loadChatHistory()
                    }
                    else -> {}
                }
            }
        }
    }

    fun sendMessage(text: String) {
        if (text.isBlank()) return

        val success = chatRepository.sendMessage(text)

        if (!success) {
            Timber.d("Message not sent")
        }
    }

    private fun loadChatHistory() {
        viewModelScope.launch {
            _chatMessages.value = chatRepository.getChatHistory()
        }
    }

    private fun connectToChat() {
        chatRepository.connect()
    }

    private fun disconnectFromChat() {
        chatRepository.disconnect()
    }

    override fun onCleared() {
        super.onCleared()
        chatRepository.disconnect()
    }
}