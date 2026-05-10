package com.example.adaftifapp.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DetailJawaban(
    val id: String = "",
    @SerialName("sesi_id")
    val sesiId: String = "",
    @SerialName("soal_id")
    val soalId: String = "",
    @SerialName("jawaban_siswa")
    val jawabanSiswa: String = "",
    val benar: Boolean = false,
    @SerialName("waktu_jawab_detik")
    val waktuJawabDetik: Int? = null
)
