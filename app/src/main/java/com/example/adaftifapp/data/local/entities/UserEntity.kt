package com.example.adaftifapp.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val uid: String,
    val nama: String,
    val email: String,
    val role: String, // "guru" or "siswa"
    val kelas: String? = null,
    val nis: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val photoUrl: String? = null,
    val phone: String? = null
)

