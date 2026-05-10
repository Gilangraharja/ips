package com.example.adaftifapp.data.repositories

import com.example.adaftifapp.data.local.dao.MateriDao
import com.example.adaftifapp.data.local.entities.MateriEntity
import com.example.adaftifapp.domain.models.Materi
import com.example.adaftifapp.domain.repositories.MateriRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MateriRepositoryImpl @Inject constructor(
    private val materiDao: MateriDao
) : MateriRepository {

    override suspend fun insertMateri(materi: Materi) {
        materiDao.insertMateri(materi.toEntity())
    }

    override suspend fun insertAllMateri(materiList: List<Materi>) {
        materiDao.insertAllMateri(materiList.map { it.toEntity() })
    }

    override suspend fun getMateriById(idMateri: String): Materi? {
        return materiDao.getMateriById(idMateri)?.toDomain()
    }

    override fun getAllMateri(): Flow<List<Materi>> {
        return materiDao.getAllMateri().map { materis ->
            materis.map { it.toDomain() }
        }
    }

    override fun getMateriByKategori(kategori: String): Flow<List<Materi>> {
        return materiDao.getMateriByKategori(kategori).map { materis ->
            materis.map { it.toDomain() }
        }
    }

    override fun getMateriByTingkat(tingkat: String): Flow<List<Materi>> {
        return materiDao.getMateriByTingkat(tingkat).map { materis ->
            materis.map { it.toDomain() }
        }
    }

    override fun getAllKategori(): Flow<List<String>> {
        return materiDao.getAllKategori()
    }

    override suspend fun updateMateri(materi: Materi) {
        materiDao.updateMateri(materi.toEntity())
    }

    override suspend fun deleteMateri(materi: Materi) {
        materiDao.deleteMateri(materi.toEntity())
    }

    override suspend fun deleteMateriById(idMateri: String) {
        materiDao.deleteMateriById(idMateri)
    }

    override suspend fun getTotalMateri(): Int {
        return materiDao.getTotalMateri()
    }

    override suspend fun searchMateri(query: String): List<Materi> {
        return materiDao.searchMateri(query).map { it.toDomain() }
    }

    private fun Materi.toEntity() = MateriEntity(
        idMateri = idMateri,
        judul = judul,
        deskripsi = deskripsi,
        isiMateri = isiMateri,
        gambar = gambar,
        videoUrl = videoUrl,
        kategori = kategori,
        tingkatKesulitan = tingkatKesulitan,
        createdBy = createdBy,
        createdAt = createdAt,
        updatedAt = updatedAt
    )

    private fun MateriEntity.toDomain() = Materi(
        idMateri = idMateri,
        judul = judul,
        deskripsi = deskripsi,
        isiMateri = isiMateri,
        gambar = gambar,
        videoUrl = videoUrl,
        kategori = kategori,
        tingkatKesulitan = tingkatKesulitan,
        createdBy = createdBy,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

