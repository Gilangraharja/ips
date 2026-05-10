package com.example.adaftifapp.domain.repositories

import com.example.adaftifapp.domain.models.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun insertUser(user: User)
    suspend fun getUserById(uid: String): User?
    suspend fun getUserByEmail(email: String): User?
    fun getUsersByRole(role: String): Flow<List<User>>
    fun getAllUsers(): Flow<List<User>>
    suspend fun updateUser(user: User)
    suspend fun deleteUser(user: User)
    suspend fun deleteUserById(uid: String)
}

