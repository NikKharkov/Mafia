package com.example.mafia.data.remote.dto.friends

import kotlinx.serialization.Serializable

@Serializable
data class Friend(
    val id: Int,
    val username: String,
    val isOnline: Boolean
)
