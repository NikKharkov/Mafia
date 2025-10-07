package com.example.mafia.data.remote.dto.private_chat

import kotlinx.serialization.Serializable

@Serializable
data class SendMessageRequest(val message: String)
