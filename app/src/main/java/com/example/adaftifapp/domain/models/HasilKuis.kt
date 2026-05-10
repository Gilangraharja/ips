package com.example.adaftifapp.domain.models

data class HasilKuis(
    val idHasil: String,
    val uidSiswa: String,
    val jumlahSoal: Int,
    val jumlahBenar: Int,
    val nilai: Int,
    val waktuPengerjaan: Long, // in milliseconds
    val tingkatKesulitanSebelumnya: String,
    val tingkatKesulitanSekarang: String,
    val hasilFuzzy: Double,
    val kategori: String,
    val tanggal: Long = System.currentTimeMillis(),
    val isSynced: Boolean = false
) {
    fun persentaseBenar(): Double = (jumlahBenar.toDouble() / jumlahSoal.toDouble()) * 100
    fun waktuPerSoal(): Long = waktuPengerjaan / jumlahSoal
}

data class QuizSession(
    val id: String = "",
    val siswaId: String = "",
    val kategori: String = "",
    val soalList: List<Soal> = emptyList(),
    val currentIndex: Int = 0,
    val jawaban: MutableMap<String, String> = mutableMapOf(),
    val startTime: Long = System.currentTimeMillis(),
    val tingkatKesulitanAwal: String = "sedang"
)

