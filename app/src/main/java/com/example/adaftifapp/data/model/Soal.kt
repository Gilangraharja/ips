package com.example.adaftifapp.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Soal(
    val id: String = "",
    @SerialName("materi_id")
    val materiId: String = "",
    val pertanyaan: String = "",
    @SerialName("pilihan_a")
    val pilihanA: String = "",
    @SerialName("pilihan_b")
    val pilihanB: String = "",
    @SerialName("pilihan_c")
    val pilihanC: String = "",
    @SerialName("pilihan_d")
    val pilihanD: String = "",
    @SerialName("jawaban_benar")
    val jawabanBenar: String = "",
    @SerialName("tingkat_kesulitan")
    val tingkatKesulitan: String = "",
    val penjelasan: String? = null,
    @SerialName("created_by")
    val createdBy: String? = null,
    @SerialName("created_at")
    val createdAt: String = "",
    @SerialName("updated_at")
    val updatedAt: String = ""
)
