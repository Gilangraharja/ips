package com.example.adaftifapp.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Profile(
    val id: String = "",
    val nama: String = "",
    val username: String = "",
    val role: String = "",
    val kelas: String? = null,
    @SerialName("foto_url")
    val fotoUrl: String? = null,
    @SerialName("created_at")
    val createdAt: String = "",
    @SerialName("updated_at")
    val updatedAt: String = ""
)
