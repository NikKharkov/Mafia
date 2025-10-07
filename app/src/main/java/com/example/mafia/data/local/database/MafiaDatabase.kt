package com.example.mafia.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.mafia.data.local.database.dao.RolesDao
import com.example.mafia.data.local.database.entities.RoleEntity

@Database(
    entities = [RoleEntity::class],
    version = 1
)
abstract class MafiaDatabase : RoomDatabase() {
    abstract fun rolesDao(): RolesDao
}