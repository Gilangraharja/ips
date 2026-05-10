package com.example.adaftifapp.data.repository

import com.example.adaftifapp.data.model.Soal
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import javax.inject.Inject

class SoalRepository @Inject constructor(
    private val supabase: SupabaseClient
) {
    suspend fun getAllSoal(): List<Soal> {
        return supabase.from("soal")
            .select()
            .decodeList<Soal>()
    }

    suspend fun getSoalByMateri(materiId: String): List<Soal> {
        return supabase.from("soal")
            .select { filter { eq("materi_id", materiId) } }
            .decodeList<Soal>()
    }

    suspend fun getSoalByKesulitan(
        materiId: String,
        kesulitan: String,
        limit: Int = 10
    ): List<Soal> {
        return supabase.from("soal")
            .select {
                filter {
                    eq("materi_id", materiId)
                    eq("tingkat_kesulitan", kesulitan)
                }
                limit(limit.toLong())
            }
            .decodeList<Soal>()
    }

    suspend fun insertSoal(soal: Soal): Result<Unit> {
        return try {
            supabase.from("soal").insert(soal)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateSoal(soal: Soal): Result<Unit> {
        return try {
            supabase.from("soal").update(soal) {
                filter { eq("id", soal.id) }
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteSoal(id: String): Result<Unit> {
        return try {
            supabase.from("soal").delete {
                filter { eq("id", id) }
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
