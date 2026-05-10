package com.example.adaftifapp.data.repositories

import com.example.adaftifapp.data.local.dao.HasilKuisDao
import com.example.adaftifapp.data.local.entities.HasilKuisEntity
import com.example.adaftifapp.domain.models.HasilKuis
import com.example.adaftifapp.domain.repositories.HasilKuisRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class HasilKuisRepositoryImpl @Inject constructor(
    private val hasilKuisDao: HasilKuisDao
) : HasilKuisRepository {

    override suspend fun insertHasil(hasil: HasilKuis) {
        hasilKuisDao.insertHasil(hasil.toEntity())
    }

    override suspend fun getHasilById(idHasil: String): HasilKuis? {
        return hasilKuisDao.getHasilById(idHasil)?.toDomain()
    }

    override fun getHasilBySiswa(uidSiswa: String): Flow<List<HasilKuis>> {
        return hasilKuisDao.getHasilBySiswa(uidSiswa).map { hasils ->
            hasils.map { it.toDomain() }
        }
    }

    override fun getHasilBySiswaAndKategori(uidSiswa: String, kategori: String): Flow<List<HasilKuis>> {
        return hasilKuisDao.getHasilBySiswaAndKategori(uidSiswa, kategori).map { hasils ->
            hasils.map { it.toDomain() }
        }
    }

    override fun getRecentHasilByKategori(kategori: String, limit: Int): Flow<List<HasilKuis>> {
        return hasilKuisDao.getRecentHasilByKategori(kategori, limit).map { hasils ->
            hasils.map { it.toDomain() }
        }
    }

    override suspend fun getAverageNilai(uidSiswa: String): Double? {
        return hasilKuisDao.getAverageNilai(uidSiswa)
    }

    override suspend fun getAverageNilaiByKategori(uidSiswa: String, kategori: String): Double? {
        return hasilKuisDao.getAverageNilaiByKategori(uidSiswa, kategori)
    }

    override suspend fun getUnsyncedResults(): List<HasilKuis> {
        return hasilKuisDao.getUnsyncedResults().map { it.toDomain() }
    }

    override suspend fun updateHasil(hasil: HasilKuis) {
        hasilKuisDao.updateHasil(hasil.toEntity())
    }

    override suspend fun deleteHasil(hasil: HasilKuis) {
        hasilKuisDao.deleteHasil(hasil.toEntity())
    }

    override suspend fun deleteHasilById(idHasil: String) {
        hasilKuisDao.deleteHasilById(idHasil)
    }

    override suspend fun getTotalKuisBySiswa(uidSiswa: String): Int {
        return hasilKuisDao.getTotalKuisBySiswa(uidSiswa)
    }

    private fun HasilKuis.toEntity() = HasilKuisEntity(
        idHasil = idHasil,
        uidSiswa = uidSiswa,
        jumlahSoal = jumlahSoal,
        jumlahBenar = jumlahBenar,
        nilai = nilai,
        waktuPengerjaan = waktuPengerjaan,
        tingkatKesulitanSebelumnya = tingkatKesulitanSebelumnya,
        tingkatKesulitanSekarang = tingkatKesulitanSekarang,
        hasilFuzzy = hasilFuzzy,
        kategori = kategori,
        tanggal = tanggal,
        isSynced = isSynced
    )

    private fun HasilKuisEntity.toDomain() = HasilKuis(
        idHasil = idHasil,
        uidSiswa = uidSiswa,
        jumlahSoal = jumlahSoal,
        jumlahBenar = jumlahBenar,
        nilai = nilai,
        waktuPengerjaan = waktuPengerjaan,
        tingkatKesulitanSebelumnya = tingkatKesulitanSebelumnya,
        tingkatKesulitanSekarang = tingkatKesulitanSekarang,
        hasilFuzzy = hasilFuzzy,
        kategori = kategori,
        tanggal = tanggal,
        isSynced = isSynced
    )
}

