package com.example.mafia.data.local.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.mafia.data.local.database.entities.RoleEntity

@Dao
interface RolesDao {
    @Query("SELECT * FROM role_entity")
    suspend fun getAllRoles(): List<RoleEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoles(roles: List<RoleEntity>)

    @Query("UPDATE role_entity SET isSelected = 1 WHERE roleId = :roleId ")
    suspend fun selectRole(roleId: Int)

    @Query("DELETE FROM role_entity")
    suspend fun clearAll()
}