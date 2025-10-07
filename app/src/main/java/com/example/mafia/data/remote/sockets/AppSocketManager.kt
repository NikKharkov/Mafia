package com.example.mafia.data.remote.sockets

import com.example.mafia.data.remote.dto.chat.ChatMessage
import com.example.mafia.domain.events.FriendNotification
import com.example.mafia.data.remote.dto.online.OnlineCountMessage
import com.example.mafia.domain.events.SocketEvent
import com.example.mafia.domain.models.SessionType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppSocketManager @Inject constructor(
    private val okHttpClient: OkHttpClient
) {
    private val connections = mutableMapOf<SessionType, WebSocket>()
    private val json = Json {
        encodeDefaults = true
        ignoreUnknownKeys = true
        classDiscriminator = "type"
    }

    private val _socketEvent = MutableSharedFlow<SocketEvent>()
    val socketEvent = _socketEvent.asSharedFlow()

    private val supervisorJob = SupervisorJob()
    private val managerScope = CoroutineScope(Dispatchers.Default + supervisorJob)

    private fun createWebSocketListener(sessionType: SessionType) = object: WebSocketListener() {

        override fun onMessage(webSocket: WebSocket, text: String) {
            super.onMessage(webSocket, text)
            managerScope.launch {
                try {
                    val event = when (sessionType) {
                        SessionType.CHAT -> {
                            val message = json.decodeFromString<ChatMessage>(text)
                            SocketEvent.Message(message)
                        }
                        SessionType.ONLINE_TRACKER -> {
                            val onlineMessage = json.decodeFromString<OnlineCountMessage>(text)
                            SocketEvent.OnlineCount(onlineMessage)
                        }
                        SessionType.FRIENDS -> {
                            val friendNotification = json.decodeFromString<FriendNotification>(text)
                            SocketEvent.FriendEvent(friendNotification)
                        }
                    }
                    _socketEvent.emit(event)
                } catch (e: Exception) {
                    Timber.e(e, "Failed to parse message for ${sessionType.name}: $text")
                    _socketEvent.emit(SocketEvent.Error(
                        code = -1,
                        message = "Parse error: ${e.message}",
                        throwable = e
                    ))
                }
            }
        }

        override fun onOpen(webSocket: WebSocket, response: Response) {
            super.onOpen(webSocket, response)
            managerScope.launch {
                _socketEvent.emit(SocketEvent.Open(sessionType))
                Timber.d("Socket opened for ${sessionType.name}")
            }
        }

        override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
            super.onClosed(webSocket, code, reason)
            managerScope.launch {
                _socketEvent.emit(SocketEvent.Closed(sessionType, code, reason))
                Timber.d("Socket closed for ${sessionType.name}")
            }
        }

        override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
            super.onFailure(webSocket, t, response)
            managerScope.launch {
                _socketEvent.emit(SocketEvent.Error(
                    code = response?.code ?: -1,
                    message = response?.message ?: "",
                    throwable = t
                ))
            }
            Timber.d("Socket failed for ${sessionType.name}")
        }
    }

    fun sendMessage(text: String, sessionType: SessionType): Boolean {
        return connections[sessionType]?.send(text) ?: false
    }

    fun connect(url: String, sessionType: SessionType) {
        disconnect(sessionType)

        val request = Request.Builder()
            .url(url)
            .build()

        val webSocket = okHttpClient.newWebSocket(request, createWebSocketListener(sessionType))
        connections[sessionType] = webSocket

        Timber.d("Socket connected to $url as ${sessionType.name}")
    }

    fun disconnect(sessionType: SessionType) {
        connections[sessionType]?.close(1000, "User disconnected")
        connections.remove(sessionType)
        Timber.d("Socket disconnected for ${sessionType.name}")
    }
}