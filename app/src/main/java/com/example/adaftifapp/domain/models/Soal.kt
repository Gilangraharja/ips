package com.example.adaftifapp.domain.models

data class Soal(
    val idSoal: String,
    val pertanyaan: String,
    val opsiA: String,
    val opsiB: String,
    val opsiC: String,
    val opsiD: String,
    val jawabanBenar: String, // A, B, C, atau D
    val tingkatKesulitan: String,
    val kategori: String,
    val pembahasan: String,
    val poin: Int = 10,
    val createdBy: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

data class SoalWithJawaban(
    val soal: Soal,
    val jawabanSiswa: String? = null
)

enum class JawabanOption {
    A, B, C, D;

    fun value(): String = this.name

    companion object {
        fun fromString(value: String): JawabanOption {
            return values().find { it.value() == value.uppercase() } ?: A
        }
    }
}

