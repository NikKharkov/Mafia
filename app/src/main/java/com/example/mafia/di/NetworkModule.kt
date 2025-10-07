package com.example.mafia.di

import com.example.mafia.data.local.database.dao.RolesDao
import com.example.mafia.data.local.preferences.UserPreferences
import com.example.mafia.data.remote.api.MafiaApiService
import com.example.mafia.data.remote.interceptors.AuthInterceptor
import com.example.mafia.data.remote.repository.auth.AuthRepository
import com.example.mafia.data.remote.repository.chat.ChatRepository
import com.example.mafia.data.remote.repository.friends.FriendsRepository
import com.example.mafia.data.remote.repository.purchases.PurchasesRepository
import com.example.mafia.data.remote.repository.user.UserRepository
import com.example.mafia.data.remote.sockets.AppSocketManager
import com.example.mafia.util.BASE_URL
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideAuthInterceptor(userPreferences: UserPreferences): AuthInterceptor {
        return AuthInterceptor(userPreferences)
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(authInterceptor: AuthInterceptor): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .connectTimeout(10, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    @Provides
    @Singleton
    fun provideMafiaApiService(retrofit: Retrofit): MafiaApiService {
        return retrofit.create(MafiaApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideAuthRepository(
        userPreferences: UserPreferences,
        mafiaApiService: MafiaApiService
    ): AuthRepository {
        return AuthRepository(userPreferences, mafiaApiService)
    }

    @Provides
    @Singleton
    fun provideUserRolesRepository(
        mafiaApiService: MafiaApiService,
        rolesDao: RolesDao
    ): UserRepository {
        return UserRepository(mafiaApiService, rolesDao)
    }

    @Provides
    @Singleton
    fun provideChatWebSocketManager(okHttpClient: OkHttpClient): AppSocketManager {
        return AppSocketManager(okHttpClient)
    }

    @Provides
    @Singleton
    fun provideChatRepository(
        mafiaApiService: MafiaApiService,
        appSocketManager: AppSocketManager
    ): ChatRepository {
        return ChatRepository(mafiaApiService, appSocketManager)
    }

    @Provides
    @Singleton
    fun provideFriendsRepository(
        mafiaApiService: MafiaApiService,
        appSocketManager: AppSocketManager
    ): FriendsRepository {
        return FriendsRepository(mafiaApiService, appSocketManager)
    }

    @Provides
    @Singleton
    fun providePurchasesRepository(
        mafiaApiService: MafiaApiService
    ): PurchasesRepository {
        return PurchasesRepository(mafiaApiService)
    }
}