package com.example.mafia.ui.screens.friends

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mafia.R
import com.example.mafia.data.remote.dto.friends.Friend
import com.example.mafia.data.remote.dto.friends.FriendRequest
import com.example.mafia.data.remote.dto.private_chat.PrivateMessage
import com.example.mafia.data.remote.repository.friends.FriendsRepository
import com.example.mafia.domain.events.FriendNotification
import com.example.mafia.domain.events.SocketEvent
import com.example.mafia.domain.models.SessionType
import com.example.mafia.services.audio.AudioManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class FriendsViewModel @Inject constructor(
    private val friendsRepository: FriendsRepository,
    private val audioManager: AudioManager
) : ViewModel() {
    private val _friends = MutableStateFlow<List<Friend>>(emptyList())
    val friends = _friends.asStateFlow()

    private val _friendRequests = MutableStateFlow<List<FriendRequest>>(emptyList())
    val friendRequests = _friendRequests.asStateFlow()

    private val _privateChatHistory = MutableStateFlow<List<PrivateMessage>>(emptyList())
    val privateChatHistory = _privateChatHistory.asStateFlow()

    private val _friendNotifications = MutableSharedFlow<String>()
    val friendNotifications = _friendNotifications.asSharedFlow()

    private var currentChatFriendId: Int? = null

    init {
        observeSocketEvents()
        connectToFriends()
    }

    private fun observeSocketEvents() {
        viewModelScope.launch {
            friendsRepository.socketEvent.collect { event ->
                when (event) {
                    is SocketEvent.FriendEvent -> {
                        audioManager.playSound(R.raw.notification_sound)
                        handleFriendEvent(event.friendNotification)
                    }

                    is SocketEvent.Open -> {
                        if (event.sessionType == SessionType.FRIENDS) {
                            loadFriendsData()
                        }
                    }

                    is SocketEvent.Closed -> {
                        if (event.sessionType == SessionType.FRIENDS) {
                            Timber.d("Friends WebSocket closed")
                        }
                    }

                    is SocketEvent.Error -> {
                        Timber.e("WebSocket error: ${event.message}")
                    }

                    else -> {}
                }
            }
        }
    }

    private suspend fun handleFriendEvent(friendNotification: FriendNotification) {
        when (friendNotification) {
            is FriendNotification.FriendRemoved -> {
                _friends.value = _friends.value.filter { it.id != friendNotification.friendId }
                _friendNotifications.emit("${friendNotification.friendUsername} deleted you from friends")
                Timber.d("Removed from friends by ${friendNotification.friendUsername}")
            }

            is FriendNotification.FriendRequestAccepted -> {
                val newFriend = Friend(
                    id = friendNotification.friendId,
                    username = friendNotification.friendUsername,
                    isOnline = friendNotification.isOnline
                )

                _friends.value = _friends.value + newFriend

                if (!friendNotification.isInitiator) {
                    _friendNotifications.emit("${friendNotification.friendUsername} accepted your friend request")
                }

                Timber.d("Friend request accepted by ${friendNotification.friendUsername}")
            }

            is FriendNotification.FriendRequestDeclined -> {
                _friendNotifications.emit("Friend ${friendNotification.fromUsername} declined your request")
                Timber.d("Friend request declined by ${friendNotification.fromUsername}")
            }

            is FriendNotification.FriendRequestReceived -> {
                val newFriendRequest = FriendRequest(
                    id = friendNotification.requestId,
                    fromUsername = friendNotification.fromUsername,
                    fromUserId = friendNotification.fromId,
                    toUserId = -1,
                    createdAt = System.currentTimeMillis()
                )

                _friendRequests.value = _friendRequests.value + newFriendRequest
                _friendNotifications.emit("New friend request from ${friendNotification.fromUsername}")
                Timber.d("Received friend request from ${friendNotification.fromUsername}")
            }

            is FriendNotification.MessageRead -> {}

            is FriendNotification.PrivateMessageReceived -> {
                if (currentChatFriendId == friendNotification.fromUserId) {
                    val newPrivateMessage = PrivateMessage(
                        id = friendNotification.messageId,
                        fromUserId = friendNotification.fromUserId,
                        toUserId = -1,
                        fromUsername = friendNotification.fromUsername,
                        toUsername = "",
                        message = friendNotification.messageText,
                        timestamp = friendNotification.timestamp,
                        isRead = false
                    )
                    _privateChatHistory.value = _privateChatHistory.value + newPrivateMessage
                } else {
                    _friendNotifications.emit("New message from ${friendNotification.fromUsername}")
                }
            }
        }
    }
    fun sendFriendRequest(username: String) {
        if (username.isBlank()) return
        viewModelScope.launch {
            friendsRepository.sendFriendsRequest(username).fold(
                onSuccess = {},
                onFailure = { error -> Timber.e(error, "Failed to send friend request") }
            )
        }
    }

    fun acceptFriendRequest(requestId: Int) {
        viewModelScope.launch {
            friendsRepository.acceptFriendRequest(requestId).fold(
                onSuccess = { response ->
                    if (response.success) {
                        _friendRequests.value = _friendRequests.value.filter { it.id != requestId }
                    }
                },
                onFailure = { error -> Timber.e(error, "Failed to accept friend request") }
            )
        }
    }

    fun declineFriendRequest(requestId: Int) {
        viewModelScope.launch {
            friendsRepository.declineFriendRequest(requestId).fold(
                onSuccess = { response ->
                    if (response.success) {
                        _friendRequests.value = _friendRequests.value.filter { it.id != requestId }
                    }
                },
                onFailure = { error -> Timber.e(error, "Failed to decline friend request") }
            )
        }
    }

    fun removeFriend(friendId: Int) {
        viewModelScope.launch {
            friendsRepository.removeFriend(friendId).fold(
                onSuccess = { response ->
                    if (response.success) {
                        _friends.value = _friends.value.filter { it.id != friendId }
                    }
                },
                onFailure = { error -> Timber.e(error, "Failed to remove friend") }
            )
        }
    }

    fun sendPrivateMessage(friendId: Int, text: String) {
        viewModelScope.launch {
            friendsRepository.sendPrivateMessage(friendId, text).fold(
                onSuccess = { message ->
                    _privateChatHistory.value = _privateChatHistory.value + message
                },
                onFailure = { error -> Timber.e(error, "Message not sent") }
            )
        }
    }

    private fun markAsRead(messageIds: List<Int>) {
        viewModelScope.launch {
            friendsRepository.markAsRead(messageIds).fold(
                onSuccess = {
                    _privateChatHistory.value = _privateChatHistory.value.map { message ->
                        if (message.id in messageIds) {
                            message.copy(isRead = true)
                        } else {
                            message
                        }
                    }
                },
                onFailure = { error -> Timber.e(error, "Messages aren't marked read") }
            )
        }
    }

    private fun loadFriendsData() {
        viewModelScope.launch {
            val friends = async { friendsRepository.getFriendsList() }.await()
            val friendRequests = async { friendsRepository.getFriendRequests() }.await()

            friends.fold(
                onSuccess = { friends -> _friends.value = friends },
                onFailure = { error -> Timber.e(error, "Failed to load friends") }
            )

            friendRequests.fold(
                onSuccess = { friendRequests -> _friendRequests.value = friendRequests },
                onFailure = { error -> Timber.e(error, "Failed to load friend requests") }
            )
        }
    }

    fun openChat(friendId: Int) {
        currentChatFriendId = friendId
        viewModelScope.launch {
            friendsRepository.getPrivateChatHistory(friendId).fold(
                onSuccess = { messages ->
                    _privateChatHistory.value = messages

                    val unreadMessages = messages
                        .filter { !it.isRead }
                        .mapNotNull { it.id }

                    if (unreadMessages.isNotEmpty()) {
                        markAsRead(unreadMessages)
                    }
                },
                onFailure = { error -> Timber.e(error, "Failed to load friend private messages") }
            )
        }
    }

    private fun connectToFriends() {
        friendsRepository.connect()
    }

    private fun disconnectFromFriends() {
        friendsRepository.disconnect()
    }

    override fun onCleared() {
        super.onCleared()
        disconnectFromFriends()
    }
}