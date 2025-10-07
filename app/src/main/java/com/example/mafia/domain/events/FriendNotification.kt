package com.example.mafia.domain.events

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonClassDiscriminator

@OptIn(ExperimentalSerializationApi::class)
@Serializable
@JsonClassDiscriminator("type")
sealed class FriendNotification {
    @Serializable
    @SerialName("friend_request_received")
    data class FriendRequestReceived(
        val requestId: Int,
        val fromId: Int,
        val fromUsername: String,
        val createdAt: Long
    ) : FriendNotification()

    @Serializable
    @SerialName("friend_request_accepted")
    data class FriendRequestAccepted(
        val friendId: Int,
        val friendUsername: String,
        val isOnline: Boolean,
        val isInitiator: Boolean
    ) : FriendNotification()

    @Serializable
    @SerialName("friend_request_declined")
    data class FriendRequestDeclined(
        val fromUserId: Int,
        val fromUsername: String
    ) : FriendNotification()

    @Serializable
    @SerialName("friend_removed")
    data class FriendRemoved(
        val friendId: Int,
        val friendUsername: String
    ) : FriendNotification()

    @Serializable
    @SerialName("private_message_received")
    data class PrivateMessageReceived(
        val messageId: Int,
        val fromUserId: Int,
        val fromUsername: String,
        val messageText: String,
        val timestamp: Long
    ) : FriendNotification()

    @Serializable
    @SerialName("message_read")
    data class MessageRead(
        val messageIds: List<Int>,
        val readBy: Int,
        val readByUsername: String
    ) : FriendNotification()
}