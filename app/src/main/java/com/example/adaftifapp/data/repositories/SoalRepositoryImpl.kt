package com.example.adaftifapp.data.repositories

import com.example.adaftifapp.data.local.dao.SoalDao
import com.example.adaftifapp.data.local.entities.SoalEntity
import com.example.adaftifapp.domain.models.Soal
import com.example.adaftifapp.domain.repositories.SoalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SoalRepositoryImpl @Inject constructor(
    private val soalDao: SoalDao
) : SoalRepository {

    override suspend fun insertSoal(soal: Soal) {
        soalDao.insertSoal(soal.toEntity())
    }

    override suspend fun insertAllSoal(soalList: List<Soal>) {
        soalDao.insertAllSoal(soalList.map { it.toEntity() })
    }

    override suspend fun getSoalById(idSoal: String): Soal? {
        return soalDao.getSoalById(idSoal)?.toDomain()
    }

    override fun getAllSoal(): Flow<List<Soal>> {
        return soalDao.getAllSoal().map { soals ->
            soals.map { it.toDomain() }
        }
    }

    override suspend fun getSoalByKategoriRandom(kategori: String, limit: Int): List<Soal> {
        return soalDao.getSoalByKategoriRandom(kategori, limit).map { it.toDomain() }
    }

    override suspend fun getSoalByTingkatRandom(tingkat: String, limit: Int): List<Soal> {
        return soalDao.getSoalByTingkatRandom(tingkat, limit).map { it.toDomain() }
    }

    override suspend fun getSoalByKategoriAndTingkatRandom(kategori: String, tingkat: String, limit: Int): List<Soal> {
        return soalDao.getSoalByKategoriAndTingkatRandom(kategori, tingkat, limit).map { it.toDomain() }
    }

    override suspend fun getTotalSoalByKategori(kategori: String): Int {
        return soalDao.getTotalSoalByKategori(kategori)
    }

    override suspend fun getTotalSoalByTingkat(tingkat: String): Int {
        return soalDao.getTotalSoalByTingkat(tingkat)
    }

    override suspend fun updateSoal(soal: Soal) {
        soalDao.updateSoal(soal.toEntity())
    }

    override suspend fun deleteSoal(soal: Soal) {
        soalDao.deleteSoal(soal.toEntity())
    }

    override suspend fun deleteSoalById(idSoal: String) {
        soalDao.deleteSoalById(idSoal)
    }

    override suspend fun getTotalSoal(): Int {
        return soalDao.getTotalSoal()
    }

    private fun Soal.toEntity() = SoalEntity(
        idSoal = idSoal,
        pertanyaan = pertanyaan,
        opsiA = opsiA,
        opsiB = opsiB,
        opsiC = opsiC,
        opsiD = opsiD,
        jawabanBenar = jawabanBenar,
        tingkatKesulitan = tingkatKesulitan,
        kategori = kategori,
        pembahasan = pembahasan,
        poin = poin,
        createdBy = createdBy,
        createdAt = createdAt,
        updatedAt = updatedAt
    )

    private fun SoalEntity.toDomain() = Soal(
        idSoal = idSoal,
        pertanyaan = pertanyaan,
        opsiA = opsiA,
        opsiB = opsiB,
        opsiC = opsiC,
        opsiD = opsiD,
        jawabanBenar = jawabanBenar,
        tingkatKesulitan = tingkatKesulitan,
        kategori = kategori,
        pembahasan = pembahasan,
        poin = poin,
        createdBy = createdBy,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

