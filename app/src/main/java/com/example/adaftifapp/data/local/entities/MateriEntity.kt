package com.example.adaftifapp.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "materi")
data class MateriEntity(
    @PrimaryKey
    val idMateri: String,
    val judul: String,
    val deskripsi: String,
    val isiMateri: String,
    val gambar: String? = null,
    val videoUrl: String? = null,
    val kategori: String, // Penjelajahan Samudra, Kolonialisme, etc.
    val tingkatKesulitan: String, // Mudah, Sedang, Sulit
    val createdBy: String, // UID of teacher
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

