package com.example.mafia.data.remote.api

import com.example.mafia.data.remote.dto.auth.AuthRequest
import com.example.mafia.data.remote.dto.auth.AuthResponse
import com.example.mafia.data.remote.dto.chat.ChatMessage
import com.example.mafia.data.remote.dto.friends.AddFriendRequest
import com.example.mafia.data.remote.dto.friends.Friend
import com.example.mafia.data.remote.dto.friends.FriendRequest
import com.example.mafia.data.remote.dto.friends.FriendRequestResponse
import com.example.mafia.data.remote.dto.private_chat.MarkReadRequest
import com.example.mafia.data.remote.dto.private_chat.PrivateMessage
import com.example.mafia.data.remote.dto.private_chat.SendMessageRequest
import com.example.mafia.data.remote.dto.purchases.PurchaseRecord
import com.example.mafia.data.remote.dto.user.BalanceInfoResponse
import com.example.mafia.data.remote.dto.user.RoleInfoResponse
import com.example.mafia.data.remote.dto.user.SelectRoleRequest
import com.example.mafia.domain.models.ApiResponse
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface MafiaApiService {
    @POST("/auth/register")
    suspend fun register(@Body request: AuthRequest): AuthResponse

    @POST("/auth/login")
    suspend fun login(@Body request: AuthRequest): AuthResponse

    @GET("/auth/validate")
    suspend fun validate(): AuthResponse

    @GET("/user/roles")
    suspend fun getUserRoles(): List<RoleInfoResponse>

    @GET("/user/balance")
    suspend fun getUserBalance(): BalanceInfoResponse

    @POST("/user/select")
    suspend fun selectRole(@Body request: SelectRoleRequest)

    @GET("/chat/history")
    suspend fun getChatHistory(): List<ChatMessage>

    @POST("/friends/request")
    suspend fun sendFriendRequest(@Body request: AddFriendRequest): FriendRequestResponse

    @GET("/friends/requests")
    suspend fun getFriendsRequests(): List<FriendRequest>

    @GET("/friends/list")
    suspend fun getFriendsList(): List<Friend>

    @POST("/friends/accept/{id}")
    suspend fun acceptFriendRequest(@Path("id") requestId: Int): ApiResponse

    @POST("/friends/decline/{id}")
    suspend fun declineFriendRequest(@Path("id") requestId: Int): ApiResponse

    @DELETE("/friends/{friendId}")
    suspend fun removeFriend(@Path("friendId") friendId: Int): ApiResponse

    @GET("/private-chat/{friendId}/history")
    suspend fun getPrivateChatHistory(@Path("friendId") friendId: Int): List<PrivateMessage>

    @POST("/private-chat/{friendId}/send")
    suspend fun sendPrivateMessage(@Path("friendId") friendId: Int, @Body request: SendMessageRequest): PrivateMessage

    @POST("/private-chat/mark-read")
    suspend fun markAsReadMessages(@Body request: MarkReadRequest): ApiResponse

    @POST("/purchases/purchase")
    suspend fun makePurchase(@Body request: PurchaseRecord): ApiResponse
}