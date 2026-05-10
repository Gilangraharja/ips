package com.example.adaftifapp.domain.usecases

import com.example.adaftifapp.domain.models.DifficultyRanges
import com.example.adaftifapp.domain.models.FuzzyInput
import com.example.adaftifapp.domain.models.FuzzyMembershipValues
import com.example.adaftifapp.domain.models.FuzzyOutput
import kotlin.math.max
import kotlin.math.min
import javax.inject.Inject

/**
 * FuzzySugenoManager implements the Fuzzy Sugeno algorithm for adaptive difficulty
 *
 * Variables:
 * 1. Nilai (Score): Rendah [0-60], Sedang [50-80], Tinggi [75-100]
 * 2. Waktu (Time): Cepat [0-10], Sedang [8-15], Lama [13-20]
 * 3. Tingkat Kesulitan Sebelumnya: Mudah [0.3], Sedang [0.5], Sulit [0.7]
 *
 * Output: Recommendation level 0.0-1.0
 * - 0.0-0.4 = Mudah (0.3)
 * - 0.41-0.6 = Sedang (0.5)
 * - 0.61-1.0 = Sulit (0.7)
 */
class FuzzySugenoManager @Inject constructor() {

    /**
     * Fuzzifikasi Nilai (Score)
     */
    private fun fuzzifyNilai(nilai: Double): Triple<Double, Double, Double> {
        val nilai = nilai.coerceIn(0.0, 100.0)

        // Rendah membership
        val rendah = when {
            nilai <= FuzzyMembershipValues.NILAI_RENDAH_MIN -> 1.0
            nilai >= FuzzyMembershipValues.NILAI_RENDAH_MAX -> 0.0
            else -> (FuzzyMembershipValues.NILAI_RENDAH_MAX - nilai) /
                    (FuzzyMembershipValues.NILAI_RENDAH_MAX - FuzzyMembershipValues.NILAI_RENDAH_MIN)
        }

        // Sedang membership (triangular)
        val sedang = when {
            nilai < FuzzyMembershipValues.NILAI_SEDANG_MIN || nilai > FuzzyMembershipValues.NILAI_SEDANG_MAX -> 0.0
            nilai <= 65.0 -> (nilai - FuzzyMembershipValues.NILAI_SEDANG_MIN) / (65.0 - FuzzyMembershipValues.NILAI_SEDANG_MIN)
            else -> (FuzzyMembershipValues.NILAI_SEDANG_MAX - nilai) / (FuzzyMembershipValues.NILAI_SEDANG_MAX - 65.0)
        }

        // Tinggi membership
        val tinggi = when {
            nilai <= FuzzyMembershipValues.NILAI_TINGGI_MIN -> 0.0
            nilai >= FuzzyMembershipValues.NILAI_TINGGI_MAX -> 1.0
            else -> (nilai - FuzzyMembershipValues.NILAI_TINGGI_MIN) /
                    (FuzzyMembershipValues.NILAI_TINGGI_MAX - FuzzyMembershipValues.NILAI_TINGGI_MIN)
        }

        return Triple(
            max(0.0, min(1.0, rendah)),
            max(0.0, min(1.0, sedang)),
            max(0.0, min(1.0, tinggi))
        )
    }

    /**
     * Fuzzifikasi Waktu (Time)
     */
    private fun fuzzifyWaktu(waktu: Double): Triple<Double, Double, Double> {
        val waktu = waktu.coerceIn(0.0, 20.0)

        // Cepat membership
        val cepat = when {
            waktu <= FuzzyMembershipValues.WAKTU_CEPAT_MIN -> 1.0
            waktu >= FuzzyMembershipValues.WAKTU_CEPAT_MAX -> 0.0
            else -> (FuzzyMembershipValues.WAKTU_CEPAT_MAX - waktu) /
                    (FuzzyMembershipValues.WAKTU_CEPAT_MAX - FuzzyMembershipValues.WAKTU_CEPAT_MIN)
        }

        // Sedang membership (triangular)
        val sedang = when {
            waktu < FuzzyMembershipValues.WAKTU_SEDANG_MIN || waktu > FuzzyMembershipValues.WAKTU_SEDANG_MAX -> 0.0
            waktu <= 11.5 -> (waktu - FuzzyMembershipValues.WAKTU_SEDANG_MIN) / (11.5 - FuzzyMembershipValues.WAKTU_SEDANG_MIN)
            else -> (FuzzyMembershipValues.WAKTU_SEDANG_MAX - waktu) / (FuzzyMembershipValues.WAKTU_SEDANG_MAX - 11.5)
        }

        // Lama membership
        val lama = when {
            waktu <= FuzzyMembershipValues.WAKTU_LAMA_MIN -> 0.0
            waktu >= FuzzyMembershipValues.WAKTU_LAMA_MAX -> 1.0
            else -> (waktu - FuzzyMembershipValues.WAKTU_LAMA_MIN) /
                    (FuzzyMembershipValues.WAKTU_LAMA_MAX - FuzzyMembershipValues.WAKTU_LAMA_MIN)
        }

        return Triple(
            max(0.0, min(1.0, cepat)),
            max(0.0, min(1.0, sedang)),
            max(0.0, min(1.0, lama))
        )
    }

    /**
     * Inference Engine - Apply Fuzzy Rules (27 rules total)
     * Returns list of (fireStrength, outputValue) pairs
     */
    private fun inferensi(
        nilaiMembership: Triple<Double, Double, Double>, // rendah, sedang, tinggi
        waktuMembership: Triple<Double, Double, Double>, // cepat, sedang, lama
        tingkatSebelumnya: Double
    ): List<Pair<Double, Double>> {
        val (nilaiRendah, nilaiSedang, nilaiTinggi) = nilaiMembership
        val (waktuCepat, waktuSedang, waktuLama) = waktuMembership

        // Determine output based on previous difficulty
        val outputMudah = FuzzyMembershipValues.OUTPUT_MUDAH
        val outputSedang = FuzzyMembershipValues.OUTPUT_SEDANG
        val outputSulit = FuzzyMembershipValues.OUTPUT_SULIT

        val rules = mutableListOf<Pair<Double, Double>>()

        // Rule 1-9: Nilai Rendah
        // 1. IF Nilai=Rendah AND Waktu=Cepat AND Kesulitan=Mudah THEN Output=Mudah
        rules.add(Pair(min(min(nilaiRendah, waktuCepat), tingkatSebelumnya), outputMudah))
        // 2. IF Nilai=Rendah AND Waktu=Cepat AND Kesulitan=Sedang THEN Output=Mudah
        rules.add(Pair(min(min(nilaiRendah, waktuCepat), 1.0 - abs(tingkatSebelumnya - 0.5)), outputMudah))
        // 3. IF Nilai=Rendah AND Waktu=Cepat AND Kesulitan=Sulit THEN Output=Sedang
        rules.add(Pair(min(min(nilaiRendah, waktuCepat), abs(tingkatSebelumnya - 0.7)), outputSedang))

        // 4. IF Nilai=Rendah AND Waktu=Sedang AND Kesulitan=Mudah THEN Output=Mudah
        rules.add(Pair(min(min(nilaiRendah, waktuSedang), tingkatSebelumnya), outputMudah))
        // 5. IF Nilai=Rendah AND Waktu=Sedang AND Kesulitan=Sedang THEN Output=Mudah
        rules.add(Pair(min(min(nilaiRendah, waktuSedang), 1.0 - abs(tingkatSebelumnya - 0.5)), outputMudah))
        // 6. IF Nilai=Rendah AND Waktu=Sedang AND Kesulitan=Sulit THEN Output=Mudah
        rules.add(Pair(min(min(nilaiRendah, waktuSedang), 1.0 - abs(tingkatSebelumnya - 0.7)), outputMudah))

        // 7. IF Nilai=Rendah AND Waktu=Lama AND Kesulitan=Mudah THEN Output=Mudah
        rules.add(Pair(min(min(nilaiRendah, waktuLama), 1.0 - tingkatSebelumnya), outputMudah))
        // 8. IF Nilai=Rendah AND Waktu=Lama AND Kesulitan=Sedang THEN Output=Mudah
        rules.add(Pair(min(min(nilaiRendah, waktuLama), 1.0 - abs(tingkatSebelumnya - 0.5)), outputMudah))
        // 9. IF Nilai=Rendah AND Waktu=Lama AND Kesulitan=Sulit THEN Output=Mudah
        rules.add(Pair(min(min(nilaiRendah, waktuLama), 1.0 - abs(tingkatSebelumnya - 0.7)), outputMudah))

        // Rule 10-18: Nilai Sedang
        // 10. IF Nilai=Sedang AND Waktu=Cepat AND Kesulitan=Mudah THEN Output=Sedang
        rules.add(Pair(min(min(nilaiSedang, waktuCepat), 1.0 - tingkatSebelumnya), outputSedang))
        // 11. IF Nilai=Sedang AND Waktu=Cepat AND Kesulitan=Sedang THEN Output=Sedang
        rules.add(Pair(min(min(nilaiSedang, waktuCepat), 0.5), outputSedang))
        // 12. IF Nilai=Sedang AND Waktu=Cepat AND Kesulitan=Sulit THEN Output=Sulit
        rules.add(Pair(min(min(nilaiSedang, waktuCepat), tingkatSebelumnya), outputSulit))

        // 13. IF Nilai=Sedang AND Waktu=Sedang AND Kesulitan=Mudah THEN Output=Sedang
        rules.add(Pair(min(min(nilaiSedang, waktuSedang), 1.0 - tingkatSebelumnya), outputSedang))
        // 14. IF Nilai=Sedang AND Waktu=Sedang AND Kesulitan=Sedang THEN Output=Sedang
        rules.add(Pair(min(min(nilaiSedang, waktuSedang), 0.5), outputSedang))
        // 15. IF Nilai=Sedang AND Waktu=Sedang AND Kesulitan=Sulit THEN Output=Sulit
        rules.add(Pair(min(min(nilaiSedang, waktuSedang), tingkatSebelumnya), outputSulit))

        // 16. IF Nilai=Sedang AND Waktu=Lama AND Kesulitan=Mudah THEN Output=Sedang
        rules.add(Pair(min(min(nilaiSedang, waktuLama), 1.0 - tingkatSebelumnya), outputSedang))
        // 17. IF Nilai=Sedang AND Waktu=Lama AND Kesulitan=Sedang THEN Output=Sedang
        rules.add(Pair(min(min(nilaiSedang, waktuLama), 0.5), outputSedang))
        // 18. IF Nilai=Sedang AND Waktu=Lama AND Kesulitan=Sulit THEN Output=Mudah
        rules.add(Pair(min(min(nilaiSedang, waktuLama), 1.0 - tingkatSebelumnya), outputMudah))

        // Rule 19-27: Nilai Tinggi
        // 19. IF Nilai=Tinggi AND Waktu=Cepat AND Kesulitan=Mudah THEN Output=Sulit
        rules.add(Pair(min(min(nilaiTinggi, waktuCepat), 1.0 - tingkatSebelumnya), outputSulit))
        // 20. IF Nilai=Tinggi AND Waktu=Cepat AND Kesulitan=Sedang THEN Output=Sulit
        rules.add(Pair(min(min(nilaiTinggi, waktuCepat), 1.0 - abs(tingkatSebelumnya - 0.5)), outputSulit))
        // 21. IF Nilai=Tinggi AND Waktu=Cepat AND Kesulitan=Sulit THEN Output=Sulit
        rules.add(Pair(min(min(nilaiTinggi, waktuCepat), tingkatSebelumnya), outputSulit))

        // 22. IF Nilai=Tinggi AND Waktu=Sedang AND Kesulitan=Mudah THEN Output=Sedang
        rules.add(Pair(min(min(nilaiTinggi, waktuSedang), 1.0 - tingkatSebelumnya), outputSedang))
        // 23. IF Nilai=Tinggi AND Waktu=Sedang AND Kesulitan=Sedang THEN Output=Sulit
        rules.add(Pair(min(min(nilaiTinggi, waktuSedang), 0.5), outputSulit))
        // 24. IF Nilai=Tinggi AND Waktu=Sedang AND Kesulitan=Sulit THEN Output=Sulit
        rules.add(Pair(min(min(nilaiTinggi, waktuSedang), tingkatSebelumnya), outputSulit))

        // 25. IF Nilai=Tinggi AND Waktu=Lama AND Kesulitan=Mudah THEN Output=Sedang
        rules.add(Pair(min(min(nilaiTinggi, waktuLama), 1.0 - tingkatSebelumnya), outputSedang))
        // 26. IF Nilai=Tinggi AND Waktu=Lama AND Kesulitan=Sedang THEN Output=Sedang
        rules.add(Pair(min(min(nilaiTinggi, waktuLama), 0.5), outputSedang))
        // 27. IF Nilai=Tinggi AND Waktu=Lama AND Kesulitan=Sulit THEN Output=Sulit
        rules.add(Pair(min(min(nilaiTinggi, waktuLama), tingkatSebelumnya), outputSulit))

        return rules
    }

    /**
     * Defuzzifikasi using Weighted Average method
     * Z = Σ(αi × zi) / Σαi
     */
    private fun defuzzify(rules: List<Pair<Double, Double>>): Double {
        if (rules.isEmpty()) return 0.5

        var numerator = 0.0
        var denominator = 0.0

        for ((fireStrength, outputValue) in rules) {
            if (fireStrength > 0.0) {
                numerator += fireStrength * outputValue
                denominator += fireStrength
            }
        }

        return if (denominator > 0.0) {
            (numerator / denominator).coerceIn(0.0, 1.0)
        } else {
            0.5
        }
    }

    /**
     * Menentukan tingkat kesulitan berdasarkan hasil fuzzy
     */
    private fun getTingkatFromFuzzyOutput(hasilFuzzy: Double): String {
        return when {
            hasilFuzzy in DifficultyRanges.MUDAH_MIN..DifficultyRanges.MUDAH_MAX -> "mudah"
            hasilFuzzy in DifficultyRanges.SEDANG_MIN..DifficultyRanges.SEDANG_MAX -> "sedang"
            hasilFuzzy in DifficultyRanges.SULIT_MIN..DifficultyRanges.SULIT_MAX -> "sulit"
            else -> "sedang"
        }
    }

    /**
     * Hitung tingkat kesulitan berikutnya
     */
    fun hitungTingkatKesulitan(input: FuzzyInput): FuzzyOutput {
        // Step 1: Fuzzifikasi
        val nilaiMembership = fuzzifyNilai(input.nilai)
        val waktuMembership = fuzzifyWaktu(input.waktu)

        // Step 2: Inferensi
        val rules = inferensi(nilaiMembership, waktuMembership, input.tingkatSebelumnya)

        // Step 3: Defuzzifikasi
        val hasilFuzzy = defuzzify(rules)

        // Step 4: Tentukan tingkat
        val tingkatKesulitan = getTingkatFromFuzzyOutput(hasilFuzzy)

        return FuzzyOutput(
            tingkatKesulitan = tingkatKesulitan,
            hasilFuzzy = hasilFuzzy
        )
    }

    companion object {
        private fun abs(value: Double): Double = kotlin.math.abs(value)
    }
}

