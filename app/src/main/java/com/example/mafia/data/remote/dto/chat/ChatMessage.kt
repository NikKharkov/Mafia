package com.example.mafia.data.remote.dto.chat

import kotlinx.serialization.Serializable

@Serializable
data class ChatMessage(
    val id: Int? = null,
    val userId: Int,
    val username: String,
    val message: String,
    val timestamp: Long
)