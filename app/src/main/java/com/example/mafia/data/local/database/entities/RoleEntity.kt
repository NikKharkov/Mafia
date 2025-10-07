package com.example.mafia.data.local.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "role_entity")
data class RoleEntity(
    @PrimaryKey val roleId: Int,
    val title: String,
    val isOwned: Boolean,
    val isSelected: Boolean,
    val roleImageUrl: String,
    val lastUpdated: Long = System.currentTimeMillis()
)
