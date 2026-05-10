package com.example.adaftifapp.domain.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Materi(
    val idMateri: String,
    val judul: String,
    val deskripsi: String,
    val isiMateri: String,
    val gambar: String? = null,
    val videoUrl: String? = null,
    val kategori: String,
    val tingkatKesulitan: String,
    val createdBy: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) : Parcelable

enum class MateriKategori {
    PENJELAJAHAN_SAMUDRA,
    KOLONIALISME,
    IMPERIALISME,
    PERGERAKAN_NASIONAL,
    NASIONALISME_INDONESIA,
    JATI_DIRI_BANGSA;

    fun displayName(): String = when (this) {
        PENJELAJAHAN_SAMUDRA -> "Penjelajahan Samudra"
        KOLONIALISME -> "Kolonialisme"
        IMPERIALISME -> "Imperialisme"
        PERGERAKAN_NASIONAL -> "Pergerakan Nasional"
        NASIONALISME_INDONESIA -> "Nasionalisme Indonesia"
        JATI_DIRI_BANGSA -> "Jati Diri Bangsa"
    }

    fun value(): String = this.name.replace("_", " ").lowercase()

    companion object {
        fun fromString(value: String): MateriKategori {
            return values().find { it.value() == value.lowercase() || it.displayName().lowercase() == value.lowercase() } ?: NASIONALISME_INDONESIA
        }
    }
}

enum class DifficultyLevel {
    MUDAH,
    SEDANG,
    SULIT;

    fun value(): String = this.name.lowercase()

    companion object {
        fun fromString(value: String): DifficultyLevel {
            return values().find { it.value() == value.lowercase() } ?: SEDANG
        }
    }
}

