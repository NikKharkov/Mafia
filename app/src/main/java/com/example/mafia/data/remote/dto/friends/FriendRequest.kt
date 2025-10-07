package com.example.mafia.data.remote.dto.friends

import kotlinx.serialization.Serializable

@Serializable
data class FriendRequest(
    val id: Int,
    val fromUsername: String,
    val fromUserId: Int,
    val toUserId: Int,
    val createdAt: Long
)
