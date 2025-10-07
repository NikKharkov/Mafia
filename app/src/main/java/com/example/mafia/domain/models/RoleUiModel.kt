package com.example.mafia.domain.models

data class RoleUiModel(
    val roleId: Int,
    val title: String,
    val isOwned: Boolean,
    val isSelected: Boolean,
    val imageUrl: String
)
