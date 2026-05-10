package com.example.adaftifapp.domain.repositories

import com.example.adaftifapp.domain.models.Soal
import kotlinx.coroutines.flow.Flow

interface SoalRepository {
    suspend fun insertSoal(soal: Soal)
    suspend fun insertAllSoal(soalList: List<Soal>)
    suspend fun getSoalById(idSoal: String): Soal?
    fun getAllSoal(): Flow<List<Soal>>
    suspend fun getSoalByKategoriRandom(kategori: String, limit: Int): List<Soal>
    suspend fun getSoalByTingkatRandom(tingkat: String, limit: Int): List<Soal>
    suspend fun getSoalByKategoriAndTingkatRandom(kategori: String, tingkat: String, limit: Int): List<Soal>
    suspend fun getTotalSoalByKategori(kategori: String): Int
    suspend fun getTotalSoalByTingkat(tingkat: String): Int
    suspend fun updateSoal(soal: Soal)
    suspend fun deleteSoal(soal: Soal)
    suspend fun deleteSoalById(idSoal: String)
    suspend fun getTotalSoal(): Int
}

