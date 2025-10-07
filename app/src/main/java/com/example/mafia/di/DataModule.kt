package com.example.mafia.di

import android.content.Context
import androidx.room.Room
import com.example.mafia.data.local.database.MafiaDatabase
import com.example.mafia.data.local.database.dao.RolesDao
import com.example.mafia.data.local.preferences.UserPreferences
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {
    @Provides
    @Singleton
    fun provideUserPreferences(@ApplicationContext context: Context): UserPreferences {
        return UserPreferences(context)
    }

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MafiaDatabase {
        return Room.databaseBuilder(
            context = context,
            klass = MafiaDatabase::class.java,
            name = "mafia_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideRolesDao(mafiaDatabase: MafiaDatabase): RolesDao {
        return mafiaDatabase.rolesDao()
    }
}