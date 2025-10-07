package com.example.mafia.data.remote.repository.user

import com.example.mafia.data.local.database.dao.RolesDao
import com.example.mafia.data.local.database.entities.RoleEntity
import com.example.mafia.data.remote.api.MafiaApiService
import com.example.mafia.data.remote.dto.user.BalanceInfoResponse
import com.example.mafia.data.remote.dto.user.SelectRoleRequest
import com.example.mafia.util.toEntity
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val mafiaApiService: MafiaApiService,
    private val rolesDao: RolesDao
) {
    private val _coinsBalance = MutableSharedFlow<Int>(replay = 1)
    val coinsBalance = _coinsBalance.asSharedFlow()

    suspend fun getUserRoles(): List<RoleEntity> {
        val cached = rolesDao.getAllRoles()

        val shouldFetchFromServer = cached.isEmpty() ||
                isCacheExpired(cached.firstOrNull()?.lastUpdated ?: 0L)

        return if (shouldFetchFromServer) {
            try {
                Timber.d("Roles fetched successfully")
                cacheRoles()
            } catch (e: Exception) {
                Timber.e(e,"Failed to fetch roles")
                cached
            }
        } else {
            cached
        }
    }

    suspend fun getUserBalance(): BalanceInfoResponse {
        return try {
            val balance = mafiaApiService.getUserBalance()
            _coinsBalance.emit(balance.coins)
            balance
        } catch (e: Exception) {
            Timber.e(e, "Error fetching balance")
            BalanceInfoResponse(-1)
        }
    }

    private suspend fun cacheRoles(): List<RoleEntity> {
        val serverRoles = mafiaApiService.getUserRoles()
        val entities = serverRoles.map { it.toEntity() }

        rolesDao.clearAll()
        rolesDao.insertRoles(entities)
        return entities
    }

    private fun isCacheExpired(lastUpdated: Long): Boolean {
        val cacheValidityTime = 60 * 60 * 1000L * 24 * 7
        return System.currentTimeMillis() - lastUpdated > cacheValidityTime
    }

    suspend fun selectRole(roleId: Int): Boolean {
        return try {
            val request = SelectRoleRequest(roleId)
            mafiaApiService.selectRole(request)
            Timber.d("Role selected successfully: $roleId")
            true
        } catch (e: Exception) {
            Timber.e("Failed to select role: ${e.message}")
            false
        }
    }
}