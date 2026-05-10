package com.example.adaftifapp.core.di

import com.example.adaftifapp.data.repository.AuthRepository
import com.example.adaftifapp.data.repository.LatihanRepository
import com.example.adaftifapp.data.repository.MateriRepository
import com.example.adaftifapp.data.repository.SoalRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.jan.supabase.SupabaseClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideAuthRepository(supabase: SupabaseClient): AuthRepository {
        return AuthRepository(supabase)
    }

    @Provides
    @Singleton
    fun provideMateriRepository(supabase: SupabaseClient): MateriRepository {
        return MateriRepository(supabase)
    }

    @Provides
    @Singleton
    fun provideSoalRepository(supabase: SupabaseClient): SoalRepository {
        return SoalRepository(supabase)
    }

    @Provides
    @Singleton
    fun provideLatihanRepository(supabase: SupabaseClient): LatihanRepository {
        return LatihanRepository(supabase)
    }
}
