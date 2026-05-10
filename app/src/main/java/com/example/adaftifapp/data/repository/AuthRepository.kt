package com.example.adaftifapp.data.repository

import com.example.adaftifapp.data.model.Profile
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import io.github.jan.supabase.postgrest.from
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val supabase: SupabaseClient
) {
    suspend fun login(email: String, password: String): Result<Profile> {
        return try {
            supabase.auth.signInWith(Email) {
                this.email = email
                this.password = password
            }
            val userId = supabase.auth.currentUserOrNull()?.id
                ?: throw Exception("Login gagal")
            val profile = supabase.from("profiles")
                .select { filter { eq("id", userId) } }
                .decodeSingle<Profile>()
            Result.success(profile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun registerSiswa(
        nama: String,
        email: String,
        password: String,
        kelas: String
    ): Result<Unit> {
        return try {
            supabase.auth.signUpWith(Email) {
                this.email = email
                this.password = password
            }
            val userId = supabase.auth.currentUserOrNull()?.id
                ?: throw Exception("Gagal membuat akun")
            val now = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).apply {
                timeZone = TimeZone.getTimeZone("UTC")
            }.format(Date())
            supabase.from("profiles").insert(
                mapOf(
                    "id" to userId,
                    "nama" to nama,
                    "username" to email.substringBefore("@"),
                    "role" to "siswa",
                    "kelas" to kelas,
                    "created_at" to now,
                    "updated_at" to now
                )
            )
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun logout() {
        supabase.auth.signOut()
    }

    suspend fun getCurrentProfile(): Profile? {
        val userId = supabase.auth.currentUserOrNull()?.id ?: return null
        return supabase.from("profiles")
            .select { filter { eq("id", userId) } }
            .decodeSingleOrNull<Profile>()
    }
}
