package com.example.adaftifapp.domain.models

data class User(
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

// Enum for roles
enum class UserRole {
    GURU,
    SISWA;

    fun value(): String = this.name.lowercase()

    companion object {
        fun fromString(value: String): UserRole {
            return values().find { it.value() == value.lowercase() } ?: SISWA
        }
    }
}

