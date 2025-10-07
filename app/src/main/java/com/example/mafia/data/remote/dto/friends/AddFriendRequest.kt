package com.example.mafia.data.remote.dto.friends

import kotlinx.serialization.Serializable

@Serializable
data class AddFriendRequest(val username: String)