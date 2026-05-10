package com.example.adaftifapp.domain.models

/**
 * Fuzzy Sugeno models for adaptive difficulty calculation
 */

// Input data model
data class FuzzyInput(
    val nilai: Double, // 0-100 (student's recent score)
    val waktu: Double, // 0-20 minutes
    val tingkatSebelumnya: Double // 0.3 (mudah), 0.5 (sedang), 0.7 (sulit)
)

// Output data model
data class FuzzyOutput(
    val tingkatKesulitan: String, // "mudah", "sedang", "sulit"
    val hasilFuzzy: Double // 0.0 - 1.0
)

// Membership function values
object FuzzyMembershipValues {
    // For "Nilai" (Score):
    const val NILAI_RENDAH_MIN = 0.0
    const val NILAI_RENDAH_MAX = 60.0
    const val NILAI_SEDANG_MIN = 50.0
    const val NILAI_SEDANG_MAX = 80.0
    const val NILAI_TINGGI_MIN = 75.0
    const val NILAI_TINGGI_MAX = 100.0

    // For "Waktu" (Time):
    const val WAKTU_CEPAT_MIN = 0.0
    const val WAKTU_CEPAT_MAX = 10.0
    const val WAKTU_SEDANG_MIN = 8.0
    const val WAKTU_SEDANG_MAX = 15.0
    const val WAKTU_LAMA_MIN = 13.0
    const val WAKTU_LAMA_MAX = 20.0

    // Output constants (Sugeno)
    const val OUTPUT_MUDAH = 0.3
    const val OUTPUT_SEDANG = 0.5
    const val OUTPUT_SULIT = 0.7
}

object DifficultyRanges {
    const val MUDAH_MIN = 0.0
    const val MUDAH_MAX = 0.4
    const val SEDANG_MIN = 0.41
    const val SEDANG_MAX = 0.6
    const val SULIT_MIN = 0.61
    const val SULIT_MAX = 1.0
}

