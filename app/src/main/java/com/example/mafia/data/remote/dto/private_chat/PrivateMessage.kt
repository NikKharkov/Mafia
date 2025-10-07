package com.example.mafia.data.remote.dto.private_chat

import kotlinx.serialization.Serializable

@Serializable
data class PrivateMessage(
    val id: Int? = null,
    val fromUserId: Int,
    val toUserId: Int,
    val fromUsername: String,
    val toUsername: String,
    val message: String,
    val timestamp: Long,
    val isRead: Boolean = false
)