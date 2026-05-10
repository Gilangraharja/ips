package com.example.adaftifapp.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.adaftifapp.data.local.entities.SoalEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SoalDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSoal(soal: SoalEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllSoal(soalList: List<SoalEntity>)

    @Query("SELECT * FROM soal WHERE idSoal = :idSoal")
    suspend fun getSoalById(idSoal: String): SoalEntity?

    @Query("SELECT * FROM soal ORDER BY createdAt DESC")
    fun getAllSoal(): Flow<List<SoalEntity>>

    @Query("SELECT * FROM soal WHERE kategori = :kategori ORDER BY RANDOM() LIMIT :limit")
    suspend fun getSoalByKategoriRandom(kategori: String, limit: Int): List<SoalEntity>

    @Query("SELECT * FROM soal WHERE tingkatKesulitan = :tingkat ORDER BY RANDOM() LIMIT :limit")
    suspend fun getSoalByTingkatRandom(tingkat: String, limit: Int): List<SoalEntity>

    @Query("SELECT * FROM soal WHERE kategori = :kategori AND tingkatKesulitan = :tingkat ORDER BY RANDOM() LIMIT :limit")
    suspend fun getSoalByKategoriAndTingkatRandom(kategori: String, tingkat: String, limit: Int): List<SoalEntity>

    @Query("SELECT COUNT(*) FROM soal WHERE kategori = :kategori")
    suspend fun getTotalSoalByKategori(kategori: String): Int

    @Query("SELECT COUNT(*) FROM soal WHERE tingkatKesulitan = :tingkat")
    suspend fun getTotalSoalByTingkat(tingkat: String): Int

    @Update
    suspend fun updateSoal(soal: SoalEntity)

    @Delete
    suspend fun deleteSoal(soal: SoalEntity)

    @Query("DELETE FROM soal WHERE idSoal = :idSoal")
    suspend fun deleteSoalById(idSoal: String)

    @Query("SELECT COUNT(*) FROM soal")
    suspend fun getTotalSoal(): Int
}

