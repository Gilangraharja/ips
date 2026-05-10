package com.example.adaftifapp.data.repositories

import com.example.adaftifapp.data.local.dao.UserDao
import com.example.adaftifapp.data.local.entities.UserEntity
import com.example.adaftifapp.domain.models.User
import com.example.adaftifapp.domain.repositories.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : UserRepository {

    override suspend fun insertUser(user: User) {
        userDao.insertUser(user.toEntity())
    }

    override suspend fun getUserById(uid: String): User? {
        return userDao.getUserById(uid)?.toDomain()
    }

    override suspend fun getUserByEmail(email: String): User? {
        return userDao.getUserByEmail(email)?.toDomain()
    }

    override fun getUsersByRole(role: String): Flow<List<User>> {
        return userDao.getUsersByRole(role).map { users ->
            users.map { it.toDomain() }
        }
    }

    override fun getAllUsers(): Flow<List<User>> {
        return userDao.getAllUsers().map { users ->
            users.map { it.toDomain() }
        }
    }

    override suspend fun updateUser(user: User) {
        userDao.updateUser(user.toEntity())
    }

    override suspend fun deleteUser(user: User) {
        userDao.deleteUser(user.toEntity())
    }

    override suspend fun deleteUserById(uid: String) {
        userDao.deleteUserById(uid)
    }

    private fun User.toEntity() = UserEntity(
        uid = uid,
        nama = nama,
        email = email,
        role = role,
        kelas = kelas,
        nis = nis,
        createdAt = createdAt,
        photoUrl = photoUrl,
        phone = phone
    )

    private fun UserEntity.toDomain() = User(
        uid = uid,
        nama = nama,
        email = email,
        role = role,
        kelas = kelas,
        nis = nis,
        createdAt = createdAt,
        photoUrl = photoUrl,
        phone = phone
    )
}

