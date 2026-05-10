package com.example.adaftifapp.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.adaftifapp.data.local.entities.MateriEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MateriDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMateri(materi: MateriEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllMateri(materiList: List<MateriEntity>)

    @Query("SELECT * FROM materi WHERE idMateri = :idMateri")
    suspend fun getMateriById(idMateri: String): MateriEntity?

    @Query("SELECT * FROM materi ORDER BY createdAt DESC")
    fun getAllMateri(): Flow<List<MateriEntity>>

    @Query("SELECT * FROM materi WHERE kategori = :kategori ORDER BY createdAt DESC")
    fun getMateriByKategori(kategori: String): Flow<List<MateriEntity>>

    @Query("SELECT * FROM materi WHERE tingkatKesulitan = :tingkat ORDER BY createdAt DESC")
    fun getMateriByTingkat(tingkat: String): Flow<List<MateriEntity>>

    @Query("SELECT DISTINCT kategori FROM materi")
    fun getAllKategori(): Flow<List<String>>

    @Update
    suspend fun updateMateri(materi: MateriEntity)

    @Delete
    suspend fun deleteMateri(materi: MateriEntity)

    @Query("DELETE FROM materi WHERE idMateri = :idMateri")
    suspend fun deleteMateriById(idMateri: String)

    @Query("SELECT COUNT(*) FROM materi")
    suspend fun getTotalMateri(): Int

    @Query("SELECT * FROM materi WHERE judul LIKE '%' || :query || '%' OR deskripsi LIKE '%' || :query || '%'")
    suspend fun searchMateri(query: String): List<MateriEntity>
}

