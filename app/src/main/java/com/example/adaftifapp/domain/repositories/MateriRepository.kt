package com.example.adaftifapp.domain.repositories

import com.example.adaftifapp.domain.models.Materi
import kotlinx.coroutines.flow.Flow

interface MateriRepository {
    suspend fun insertMateri(materi: Materi)
    suspend fun insertAllMateri(materiList: List<Materi>)
    suspend fun getMateriById(idMateri: String): Materi?
    fun getAllMateri(): Flow<List<Materi>>
    fun getMateriByKategori(kategori: String): Flow<List<Materi>>
    fun getMateriByTingkat(tingkat: String): Flow<List<Materi>>
    fun getAllKategori(): Flow<List<String>>
    suspend fun updateMateri(materi: Materi)
    suspend fun deleteMateri(materi: Materi)
    suspend fun deleteMateriById(idMateri: String)
    suspend fun getTotalMateri(): Int
    suspend fun searchMateri(query: String): List<Materi>
}

