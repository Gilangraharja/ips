package com.example.adaftifapp.data.repository

import com.example.adaftifapp.data.model.DetailJawaban
import com.example.adaftifapp.data.model.SesiLatihan
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import javax.inject.Inject

class LatihanRepository @Inject constructor(
    private val supabase: SupabaseClient
) {
    suspend fun simpanSesi(sesi: SesiLatihan): Result<String> {
        return try {
            val result = supabase.from("sesi_latihan")
                .insert(sesi) { select() }
                .decodeSingle<SesiLatihan>()
            Result.success(result.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun simpanDetailJawaban(detailList: List<DetailJawaban>) {
        supabase.from("detail_jawaban").insert(detailList)
    }

    suspend fun getSesiTerakhir(siswaId: String, materiId: String): SesiLatihan? {
        return supabase.from("sesi_latihan")
            .select {
                filter {
                    eq("siswa_id", siswaId)
                    eq("materi_id", materiId)
                }
                order("tanggal", Order.DESCENDING)
                limit(1)
            }
            .decodeSingleOrNull<SesiLatihan>()
    }

    suspend fun getRiwayatSiswa(siswaId: String): List<SesiLatihan> {
        return supabase.from("sesi_latihan")
            .select {
                filter { eq("siswa_id", siswaId) }
                order("tanggal", Order.DESCENDING)
            }
            .decodeList<SesiLatihan>()
    }

    suspend fun getAllSesiLaporan(): List<SesiLatihan> {
        return supabase.from("sesi_latihan")
            .select { order("tanggal", Order.DESCENDING) }
            .decodeList<SesiLatihan>()
    }

    suspend fun getDetailJawaban(sesiId: String): List<DetailJawaban> {
        return supabase.from("detail_jawaban")
            .select { filter { eq("sesi_id", sesiId) } }
            .decodeList<DetailJawaban>()
    }
}
