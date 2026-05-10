package com.example.adaftifapp.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Materi(
    val id: String = "",
    val judul: String = "",
    @SerialName("sub_bab")
    val subBab: String? = null,
    val konten: String = "",
    @SerialName("gambar_url")
    val gambarUrl: String? = null,
    val urutan: Int = 0,
    @SerialName("created_by")
    val createdBy: String? = null,
    @SerialName("created_at")
    val createdAt: String = "",
    @SerialName("updated_at")
    val updatedAt: String = ""
)
