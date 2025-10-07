package com.example.mafia.data.remote.repository.chat

import com.example.mafia.data.remote.api.MafiaApiService
import com.example.mafia.data.remote.dto.chat.ChatMessage
import com.example.mafia.data.remote.sockets.AppSocketManager
import com.example.mafia.domain.models.SessionType
import com.example.mafia.util.SOCKET_BASE_URL
import timber.log.Timber
import javax.inject.Singleton

@Singleton
class ChatRepository(
    private val mafiaApiService: MafiaApiService,
    private val appSocketManager: AppSocketManager
) {
    val socketEvent = appSocketManager.socketEvent

    suspend fun getChatHistory(): List<ChatMessage> {
        return try {
            mafiaApiService.getChatHistory()
        } catch (e: Exception) {
            Timber.e("Error fetching chat history: $e")
            emptyList()
        }
    }

    fun sendMessage(text: String): Boolean {
        return appSocketManager.sendMessage(text, SessionType.CHAT)
    }

    fun connect() = appSocketManager.connect("$SOCKET_BASE_URL/chat/global", SessionType.CHAT)

    fun disconnect() = appSocketManager.disconnect(SessionType.CHAT)
}