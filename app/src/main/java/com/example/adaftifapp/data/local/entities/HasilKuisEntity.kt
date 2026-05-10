package com.example.adaftifapp.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(
    tableName = "hasil_kuis",
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["uid"],
            childColumns = ["uidSiswa"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class HasilKuisEntity(
    @PrimaryKey
    val idHasil: String,
    val uidSiswa: String,
    val jumlahSoal: Int,
    val jumlahBenar: Int,
    val nilai: Int,
    val waktuPengerjaan: Long, // in milliseconds
    val tingkatKesulitanSebelumnya: String, // Mudah, Sedang, Sulit
    val tingkatKesulitanSekarang: String, // calculated by Fuzzy algorithm
    val hasilFuzzy: Double, // 0.0 - 1.0
    val kategori: String,
    val tanggal: Long = System.currentTimeMillis(),
    val isSynced: Boolean = false
)

