package com.example.mafia.util

import com.example.mafia.data.local.database.entities.RoleEntity
import com.example.mafia.data.remote.dto.user.RoleInfoResponse
import com.example.mafia.domain.models.RoleUiModel

fun RoleInfoResponse.toEntity(): RoleEntity = RoleEntity(
    roleId = this.roleId,
    title = this.title,
    isOwned = this.isOwned,
    isSelected = this.isSelected,
    roleImageUrl = this.roleImageUrl
)

fun RoleEntity.toUiModel(): RoleUiModel = RoleUiModel(
    roleId = this.roleId,
    title = this.title,
    isOwned = this.isOwned,
    isSelected = this.isSelected,
    imageUrl = this.roleImageUrl
)