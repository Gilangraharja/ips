package com.example.adaftifapp.data.repository

import com.example.adaftifapp.data.model.Materi
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.storage.storage
import javax.inject.Inject

class MateriRepository @Inject constructor(
    private val supabase: SupabaseClient
) {
    suspend fun getAllMateri(): List<Materi> {
        return supabase.from("materi")
            .select { order("urutan", io.github.jan.supabase.postgrest.query.Order.ASCENDING) }
            .decodeList<Materi>()
    }

    suspend fun getMateriById(id: String): Materi? {
        return supabase.from("materi")
            .select { filter { eq("id", id) } }
            .decodeSingleOrNull<Materi>()
    }

    suspend fun insertMateri(materi: Materi): Result<Unit> {
        return try {
            supabase.from("materi").insert(materi)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateMateri(materi: Materi): Result<Unit> {
        return try {
            supabase.from("materi").update(materi) {
                filter { eq("id", materi.id) }
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteMateri(id: String): Result<Unit> {
        return try {
            supabase.from("materi").delete {
                filter { eq("id", id) }
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun uploadImage(fileName: String, bytes: ByteArray): Result<String> {
        return try {
            val bucket = supabase.storage.from("materi-images")
            bucket.upload(fileName, bytes, upsert = true)
            val url = bucket.publicUrl(fileName)
            Result.success(url)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
