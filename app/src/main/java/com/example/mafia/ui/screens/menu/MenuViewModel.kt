package com.example.mafia.ui.screens.menu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mafia.data.local.preferences.UserPreferences
import com.example.mafia.data.remote.repository.user.UserRepository
import com.example.mafia.data.remote.sockets.AppSocketManager
import com.example.mafia.domain.events.SocketEvent
import com.example.mafia.domain.models.RoleUiModel
import com.example.mafia.domain.models.SessionType
import com.example.mafia.domain.models.User
import com.example.mafia.util.SOCKET_BASE_URL
import com.example.mafia.util.toUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class MenuViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val userPreferences: UserPreferences,
    private val appSocketManager: AppSocketManager
) : ViewModel() {
    private val _roles = MutableStateFlow<List<RoleUiModel>>(emptyList())
    val roles: StateFlow<List<RoleUiModel>> = _roles.asStateFlow()

    private val _user = MutableStateFlow(User())
    val user: StateFlow<User> = _user.asStateFlow()

    private val _coinsBalance = MutableStateFlow(0)
    val coinsBalance = _coinsBalance.asStateFlow()

    private val _currentImageIndex = MutableStateFlow(0)
    val currentImageIndex: StateFlow<Int> = _currentImageIndex.asStateFlow()

    private val _onlineCount = MutableStateFlow(0)
    val onlineCount: StateFlow<Int> = _onlineCount.asStateFlow()

    init {
        viewModelScope.launch {
            launch { getUser() }
            launch { getUserRoles() }
            launch { observeUserBalance() }
            connectToSocket()
            observeSocketEvents()
        }
    }

    fun nextImage() {
        if (_roles.value.isNotEmpty()) {
            _currentImageIndex.value = (_currentImageIndex.value + 1) % _roles.value.size
        }
    }

    fun previousImage() {
        if (_roles.value.isNotEmpty()) {
            _currentImageIndex.value = if (_currentImageIndex.value == 0) {
                _roles.value.size - 1
            } else {
                _currentImageIndex.value - 1
            }
        }
    }

    private fun getUser() {
        viewModelScope.launch {
            try {
                _user.value = userPreferences.getUser() ?: User(login = "John Doe", token = "")
            } catch (e: Exception) {
                Timber.e(Exception("Failed to fetch user: $e"))
            }
        }
    }

    private fun getUserRoles() {
        viewModelScope.launch {
            try {
                val rolesList = userRepository.getUserRoles().map { it.toUiModel() }
                _roles.value = rolesList
                if (rolesList.isNotEmpty() && _currentImageIndex.value >= rolesList.size) {
                    _currentImageIndex.value = 0
                }
            } catch (e: Exception) {
                Timber.e(Exception("Failed to fetch roles: $e"))
            }
        }
    }

    private fun observeUserBalance() {
        viewModelScope.launch {
            userRepository.coinsBalance.collect { balance ->
                _coinsBalance.value = balance
            }
        }
    }

    fun selectRole(roleId: Int) {
        viewModelScope.launch {
            try {
                val success = userRepository.selectRole(roleId)

                if (success) {
                    Timber.d("Role selected successfully")
                } else {
                    Timber.e("Failed to select role")
                }
            } catch (e: Exception) {
                Timber.e("Error selecting role: ${e.message}")
            }
        }
    }

    private fun observeSocketEvents() {
        viewModelScope.launch {
            appSocketManager.socketEvent.collect { event ->
                when (event) {
                    is SocketEvent.OnlineCount -> {
                        _onlineCount.value = event.onlineCountMessage.onlineCount
                    }

                    is SocketEvent.Open -> {
                        Timber.d("Online tracker connected")
                    }

                    is SocketEvent.Error -> {
                        Timber.e("Online tracker error: ${event.message}")
                    }

                    else -> {}
                }
            }
        }
    }

    private fun connectToSocket() {
        appSocketManager.connect("$SOCKET_BASE_URL/online", SessionType.ONLINE_TRACKER)
    }

    override fun onCleared() {
        super.onCleared()
        appSocketManager.disconnect(SessionType.ONLINE_TRACKER)
    }
}