package com.example.adaftifapp.di

import com.example.adaftifapp.data.repositories.HasilKuisRepositoryImpl
import com.example.adaftifapp.data.repositories.MateriRepositoryImpl
import com.example.adaftifapp.data.repositories.SoalRepositoryImpl
import com.example.adaftifapp.data.repositories.UserRepositoryImpl
import com.example.adaftifapp.domain.repositories.HasilKuisRepository
import com.example.adaftifapp.domain.repositories.MateriRepository
import com.example.adaftifapp.domain.repositories.SoalRepository
import com.example.adaftifapp.domain.repositories.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Singleton
    @Binds
    abstract fun bindUserRepository(
        impl: UserRepositoryImpl
    ): UserRepository

    @Singleton
    @Binds
    abstract fun bindMateriRepository(
        impl: MateriRepositoryImpl
    ): MateriRepository

    @Singleton
    @Binds
    abstract fun bindSoalRepository(
        impl: SoalRepositoryImpl
    ): SoalRepository

    @Singleton
    @Binds
    abstract fun bindHasilKuisRepository(
        impl: HasilKuisRepositoryImpl
    ): HasilKuisRepository
}

