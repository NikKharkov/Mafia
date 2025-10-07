package com.example.mafia.data.remote.dto.online

import kotlinx.serialization.Serializable

@Serializable
data class OnlineCountMessage(
    val onlineCount: Int,
    val timestamp: Long = System.currentTimeMillis()
)