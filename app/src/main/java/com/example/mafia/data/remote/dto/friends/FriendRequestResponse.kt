package com.example.mafia.data.remote.dto.friends

import kotlinx.serialization.Serializable

@Serializable
data class FriendRequestResponse(
    val success: Boolean,
    val message: String,
    val requestId: Int? = null
)
