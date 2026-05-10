package com.example.adaftifapp.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SesiLatihan(
    val id: String = "",
    @SerialName("siswa_id")
    val siswaId: String = "",
    @SerialName("materi_id")
    val materiId: String = "",
    val tanggal: String = "",
    val nilai: Float = 0f,
    @SerialName("waktu_pengerjaan_menit")
    val waktuPengerjaanMenit: Float = 0f,
    @SerialName("tingkat_kesulitan_awal")
    val tingkatKesulitanAwal: String = "",
    @SerialName("output_fuzzy_z")
    val outputFuzzyZ: Float = 0f,
    @SerialName("tingkat_kesulitan_output")
    val tingkatKesulitanOutput: String = "",
    @SerialName("total_soal")
    val totalSoal: Int = 0,
    @SerialName("jumlah_benar")
    val jumlahBenar: Int = 0
)
