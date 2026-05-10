package com.example.adaftifapp.domain.repositories

import com.example.adaftifapp.domain.models.HasilKuis
import kotlinx.coroutines.flow.Flow

interface HasilKuisRepository {
    suspend fun insertHasil(hasil: HasilKuis)
    suspend fun getHasilById(idHasil: String): HasilKuis?
    fun getHasilBySiswa(uidSiswa: String): Flow<List<HasilKuis>>
    fun getHasilBySiswaAndKategori(uidSiswa: String, kategori: String): Flow<List<HasilKuis>>
    fun getRecentHasilByKategori(kategori: String, limit: Int): Flow<List<HasilKuis>>
    suspend fun getAverageNilai(uidSiswa: String): Double?
    suspend fun getAverageNilaiByKategori(uidSiswa: String, kategori: String): Double?
    suspend fun getUnsyncedResults(): List<HasilKuis>
    suspend fun updateHasil(hasil: HasilKuis)
    suspend fun deleteHasil(hasil: HasilKuis)
    suspend fun deleteHasilById(idHasil: String)
    suspend fun getTotalKuisBySiswa(uidSiswa: String): Int
}

