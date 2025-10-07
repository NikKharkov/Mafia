package com.example.mafia.data.remote.repository.friends

import com.example.mafia.data.remote.api.MafiaApiService
import com.example.mafia.data.remote.dto.friends.AddFriendRequest
import com.example.mafia.data.remote.dto.friends.Friend
import com.example.mafia.data.remote.dto.friends.FriendRequest
import com.example.mafia.data.remote.dto.friends.FriendRequestResponse
import com.example.mafia.data.remote.dto.private_chat.MarkReadRequest
import com.example.mafia.data.remote.dto.private_chat.PrivateMessage
import com.example.mafia.data.remote.dto.private_chat.SendMessageRequest
import com.example.mafia.data.remote.sockets.AppSocketManager
import com.example.mafia.domain.models.ApiResponse
import com.example.mafia.domain.models.SessionType
import com.example.mafia.util.SOCKET_BASE_URL
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FriendsRepository @Inject constructor(
    private val mafiaApiService: MafiaApiService,
    private val appSocketManager: AppSocketManager
) {
    val socketEvent = appSocketManager.socketEvent

    suspend fun sendFriendsRequest(username: String): Result<FriendRequestResponse> {
        return try {
            val request = AddFriendRequest(username)
            val response = mafiaApiService.sendFriendRequest(request)

            if (response.success) {
                Timber.d("Friend request sent successfully: ${response.message}")
            } else {
                Timber.w("Failed to send friend request: ${response.message}")
            }
            Result.success(response)
        } catch (e: Exception) {
            Timber.e(e, "Error sending friend request to $username")
            Result.failure(e)
        }
    }

    suspend fun getFriendsList(): Result<List<Friend>> {
        return try {
            val friends = mafiaApiService.getFriendsList()
            Timber.d("Loaded ${friends.size} friends")
            Result.success(friends)
        } catch (e: Exception) {
            Timber.e(e, "Error loading friends list")
            Result.failure(e)
        }
    }

    suspend fun getFriendRequests(): Result<List<FriendRequest>> {
        return try {
            val requests = mafiaApiService.getFriendsRequests()
            Timber.d("Loaded ${requests.size} friend requests")
            Result.success(requests)
        } catch (e: Exception) {
            Timber.e(e, "Error loading friend requests")
            Result.failure(e)
        }
    }

    suspend fun acceptFriendRequest(requestId: Int): Result<ApiResponse> {
        return try {
            val response = mafiaApiService.acceptFriendRequest(requestId)

            if (response.success) {
                Timber.d("Friend request accepted: ${response.message}")
            } else {
                Timber.w("Failed to accept friend request: ${response.message}")
            }

            Result.success(response)
        } catch (e: Exception) {
            Timber.e(e, "Error accepting friend request $requestId")
            Result.failure(e)
        }
    }

    suspend fun declineFriendRequest(requestId: Int): Result<ApiResponse> {
        return try {
            val response = mafiaApiService.declineFriendRequest(requestId)

            if (response.success) {
                Timber.d("Friend request declined: ${response.message}")
            } else {
                Timber.w("Failed to decline friend request: ${response.message}")
            }

            Result.success(response)
        } catch (e: Exception) {
            Timber.e(e, "Error declining friend request $requestId")
            Result.failure(e)
        }
    }

    suspend fun removeFriend(friendId: Int): Result<ApiResponse> {
        return try {
            val response = mafiaApiService.removeFriend(friendId)

            if (response.success) {
                Timber.d("Friend removed: ${response.message}")
            } else {
                Timber.w("Failed to remove friend: ${response.message}")
            }

            Result.success(response)
        } catch (e: Exception) {
            Timber.e(e, "Error removing friend $friendId")
            Result.failure(e)
        }
    }

    suspend fun getPrivateChatHistory(friendId: Int): Result<List<PrivateMessage>> {
        return try {
            val privateMessages = mafiaApiService.getPrivateChatHistory(friendId)
            Timber.d("Successfully loaded ${privateMessages.size} messages for friend id $friendId")
            Result.success(privateMessages)
        } catch (e: Exception) {
            Timber.e(e,"Error loading private messages for friend id $friendId")
            Result.failure(e)
        }
    }

    suspend fun sendPrivateMessage(friendId: Int, message: String): Result<PrivateMessage> {
        return try {
            val response = mafiaApiService.sendPrivateMessage(friendId, SendMessageRequest(message))
            Timber.d("Message sent successfully $response")
            Result.success(response)
        } catch (e: Exception) {
            Timber.e(e,"Error sending message")
            Result.failure(e)
        }
    }

    suspend fun markAsRead(messageIds: List<Int>): Result<ApiResponse> {
        return try {
            val response = mafiaApiService.markAsReadMessages(MarkReadRequest(messageIds))
            Timber.d("Messages marked as read successfully $response")
            Result.success(response)
        } catch (e: Exception) {
            Timber.e(e,"Error marking read messages")
            Result.failure(e)
        }
    }

    fun connect() = appSocketManager.connect("$SOCKET_BASE_URL/friends/notifications", SessionType.FRIENDS)

    fun disconnect() = appSocketManager.disconnect(SessionType.FRIENDS)
}