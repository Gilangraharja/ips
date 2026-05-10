package com.example.adaftifapp.core.utils

object FuzzySugenoCalculator {

    enum class TingkatKesulitan { MUDAH, SEDANG, SULIT }

    data class HasilFuzzy(
        val nilaiZ: Float,
        val kategori: TingkatKesulitan
    )

    // A. FUZZIFIKASI - VARIABEL NILAI (0-100)
    private fun muNilaiRendah(x: Float): Float = when {
        x <= 50f -> 1f
        x < 60f  -> (60f - x) / (60f - 50f)
        else     -> 0f
    }

    private fun muNilaiSedang(x: Float): Float = when {
        x < 50f || x > 80f -> 0f
        x <= 60f            -> (x - 50f) / (60f - 50f)
        else                -> (80f - x) / (80f - 60f)
    }

    private fun muNilaiTinggi(x: Float): Float = when {
        x <= 75f  -> 0f
        x < 100f  -> (x - 75f) / (100f - 75f)
        else      -> 1f
    }

    // B. FUZZIFIKASI - VARIABEL WAKTU (0-20 menit)
    private fun muWaktuCepat(y: Float): Float = when {
        y <= 5f -> 1f
        y < 10f -> (10f - y) / (10f - 5f)
        else    -> 0f
    }

    private fun muWaktuNormal(y: Float): Float = when {
        y < 8f || y > 15f  -> 0f
        y <= 10f            -> (y - 8f) / (10f - 8f)
        y <= 13f            -> 1f
        else                -> (15f - y) / (15f - 13f)
    }

    private fun muWaktuLambat(y: Float): Float = when {
        y <= 13f -> 0f
        y < 15f  -> (y - 13f) / (15f - 13f)
        else     -> 1f
    }

    // C. FUZZIFIKASI - KESULITAN SEBELUMNYA (Singleton)
    private fun muKesulitanMudah(s: TingkatKesulitan) = if (s == TingkatKesulitan.MUDAH) 1f else 0f
    private fun muKesulitanSedang(s: TingkatKesulitan) = if (s == TingkatKesulitan.SEDANG) 1f else 0f
    private fun muKesulitanSulit(s: TingkatKesulitan) = if (s == TingkatKesulitan.SULIT) 1f else 0f

    // D. INFERENSI + DEFUZZIFIKASI (27 Rules)
    fun hitung(
        nilai: Float,
        waktuMenit: Float,
        kesulitanSebelumnya: TingkatKesulitan
    ): HasilFuzzy {
        val nR = muNilaiRendah(nilai)
        val nS = muNilaiSedang(nilai)
        val nT = muNilaiTinggi(nilai)

        val wC = muWaktuCepat(waktuMenit)
        val wN = muWaktuNormal(waktuMenit)
        val wL = muWaktuLambat(waktuMenit)

        val kM = muKesulitanMudah(kesulitanSebelumnya)
        val kS = muKesulitanSedang(kesulitanSebelumnya)
        val kT = muKesulitanSulit(kesulitanSebelumnya)

        val rules = listOf(
            // Nilai Rendah (9 rules)
            Pair(minOf(nR, wL, kT), 0.5f),
            Pair(minOf(nR, wL, kS), 0.3f),
            Pair(minOf(nR, wL, kM), 0.3f),
            Pair(minOf(nR, wN, kT), 0.5f),
            Pair(minOf(nR, wN, kS), 0.3f),
            Pair(minOf(nR, wN, kM), 0.3f),
            Pair(minOf(nR, wC, kT), 0.5f),
            Pair(minOf(nR, wC, kS), 0.3f),
            Pair(minOf(nR, wC, kM), 0.3f),
            // Nilai Sedang (9 rules)
            Pair(minOf(nS, wL, kT), 0.5f),
            Pair(minOf(nS, wL, kS), 0.5f),
            Pair(minOf(nS, wL, kM), 0.3f),
            Pair(minOf(nS, wN, kT), 0.5f),
            Pair(minOf(nS, wN, kS), 0.5f),
            Pair(minOf(nS, wN, kM), 0.5f),
            Pair(minOf(nS, wC, kT), 0.5f),
            Pair(minOf(nS, wC, kS), 0.7f),
            Pair(minOf(nS, wC, kM), 0.5f),
            // Nilai Tinggi (9 rules)
            Pair(minOf(nT, wL, kT), 0.7f),
            Pair(minOf(nT, wL, kS), 0.7f),
            Pair(minOf(nT, wL, kM), 0.5f),
            Pair(minOf(nT, wN, kT), 0.7f),
            Pair(minOf(nT, wN, kS), 0.7f),
            Pair(minOf(nT, wN, kM), 0.5f),
            Pair(minOf(nT, wC, kT), 0.7f),
            Pair(minOf(nT, wC, kS), 0.7f),
            Pair(minOf(nT, wC, kM), 0.5f)
        )

        val sumAlphaZ = rules.sumOf { (alpha, z) -> (alpha * z).toDouble() }.toFloat()
        val sumAlpha = rules.sumOf { (alpha, _) -> alpha.toDouble() }.toFloat()

        val z = if (sumAlpha > 0f) sumAlphaZ / sumAlpha else 0.3f

        val kategori = when {
            z < 0.4f  -> TingkatKesulitan.MUDAH
            z <= 0.6f -> TingkatKesulitan.SEDANG
            else      -> TingkatKesulitan.SULIT
        }

        return HasilFuzzy(nilaiZ = z, kategori = kategori)
    }

    fun fromString(str: String): TingkatKesulitan = when (str.lowercase()) {
        "mudah" -> TingkatKesulitan.MUDAH
        "sulit" -> TingkatKesulitan.SULIT
        else    -> TingkatKesulitan.SEDANG
    }

    fun TingkatKesulitan.toLabel(): String = when (this) {
        TingkatKesulitan.MUDAH  -> "mudah"
        TingkatKesulitan.SEDANG -> "sedang"
        TingkatKesulitan.SULIT  -> "sulit"
    }
}
