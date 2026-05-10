package com.example.adaftifapp.di

import android.content.Context
import androidx.room.Room
import com.example.adaftifapp.data.local.SmartIPSDatabase
import com.example.adaftifapp.data.local.dao.HasilKuisDao
import com.example.adaftifapp.data.local.dao.MateriDao
import com.example.adaftifapp.data.local.dao.SoalDao
import com.example.adaftifapp.data.local.dao.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Singleton
    @Provides
    fun provideSmartIPSDatabase(
        @ApplicationContext context: Context
    ): SmartIPSDatabase {
        return SmartIPSDatabase.getDatabase(context)
    }

    @Singleton
    @Provides
    fun provideUserDao(database: SmartIPSDatabase): UserDao {
        return database.userDao()
    }

    @Singleton
    @Provides
    fun provideMateriDao(database: SmartIPSDatabase): MateriDao {
        return database.materiDao()
    }

    @Singleton
    @Provides
    fun provideSoalDao(database: SmartIPSDatabase): SoalDao {
        return database.soalDao()
    }

    @Singleton
    @Provides
    fun provideHasilKuisDao(database: SmartIPSDatabase): HasilKuisDao {
        return database.hasilKuisDao()
    }
}

