package com.example.adaftifapp.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "soal")
data class SoalEntity(
    @PrimaryKey
    val idSoal: String,
    val pertanyaan: String,
    val opsiA: String,
    val opsiB: String,
    val opsiC: String,
    val opsiD: String,
    val jawabanBenar: String, // A, B, C, atau D
    val tingkatKesulitan: String, // Mudah, Sedang, Sulit
    val kategori: String,
    val pembahasan: String,
    val poin: Int = 10,
    val createdBy: String, // UID of teacher
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

