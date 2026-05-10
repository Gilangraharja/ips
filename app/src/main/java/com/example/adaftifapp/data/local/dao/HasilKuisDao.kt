package com.example.adaftifapp.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.adaftifapp.data.local.entities.HasilKuisEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HasilKuisDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHasil(hasil: HasilKuisEntity)

    @Query("SELECT * FROM hasil_kuis WHERE idHasil = :idHasil")
    suspend fun getHasilById(idHasil: String): HasilKuisEntity?

    @Query("SELECT * FROM hasil_kuis WHERE uidSiswa = :uidSiswa ORDER BY tanggal DESC")
    fun getHasilBySiswa(uidSiswa: String): Flow<List<HasilKuisEntity>>

    @Query("SELECT * FROM hasil_kuis WHERE uidSiswa = :uidSiswa AND kategori = :kategori ORDER BY tanggal DESC")
    fun getHasilBySiswaAndKategori(uidSiswa: String, kategori: String): Flow<List<HasilKuisEntity>>

    @Query("SELECT * FROM hasil_kuis WHERE kategori = :kategori ORDER BY tanggal DESC LIMIT :limit")
    fun getRecentHasilByKategori(kategori: String, limit: Int): Flow<List<HasilKuisEntity>>

    @Query("SELECT AVG(nilai) FROM hasil_kuis WHERE uidSiswa = :uidSiswa")
    suspend fun getAverageNilai(uidSiswa: String): Double?

    @Query("SELECT AVG(nilai) FROM hasil_kuis WHERE uidSiswa = :uidSiswa AND kategori = :kategori")
    suspend fun getAverageNilaiByKategori(uidSiswa: String, kategori: String): Double?

    @Query("SELECT * FROM hasil_kuis WHERE isSynced = 0")
    suspend fun getUnsyncedResults(): List<HasilKuisEntity>

    @Update
    suspend fun updateHasil(hasil: HasilKuisEntity)

    @Delete
    suspend fun deleteHasil(hasil: HasilKuisEntity)

    @Query("DELETE FROM hasil_kuis WHERE idHasil = :idHasil")
    suspend fun deleteHasilById(idHasil: String)

    @Query("SELECT COUNT(*) FROM hasil_kuis WHERE uidSiswa = :uidSiswa")
    suspend fun getTotalKuisBySiswa(uidSiswa: String): Int
}

