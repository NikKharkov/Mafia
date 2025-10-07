package com.example.mafia.data.remote.dto.user

import kotlinx.serialization.Serializable

@Serializable
data class RoleInfoResponse(
    val roleId: Int,
    val title: String,
    val isOwned: Boolean,
    val isSelected: Boolean,
    val roleImageUrl: String
)
