package com.example.mafia.domain.events

import com.example.mafia.data.remote.dto.chat.ChatMessage
import com.example.mafia.domain.events.FriendNotification
import com.example.mafia.data.remote.dto.online.OnlineCountMessage
import com.example.mafia.domain.models.SessionType

sealed class SocketEvent {
    data class Message(val message: ChatMessage): SocketEvent()
    data class OnlineCount(val onlineCountMessage: OnlineCountMessage): SocketEvent()
    data class FriendEvent(val friendNotification: FriendNotification): SocketEvent()
    data class Error(
        val code: Int,
        val message: String,
        val throwable: Throwable
    ) : SocketEvent()
    data class Open(val sessionType: SessionType) : SocketEvent()
    data class Closed(
        val sessionType: SessionType,
        val code: Int,
        val reason: String
    ) : SocketEvent()
}