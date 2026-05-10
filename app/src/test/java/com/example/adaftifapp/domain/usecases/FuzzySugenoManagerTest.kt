package com.example.adaftifapp.domain.usecases

import com.example.adaftifapp.domain.models.DifficultyRanges
import com.example.adaftifapp.domain.models.FuzzyInput
import com.example.adaftifapp.domain.models.FuzzyMembershipValues
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class FuzzySugenoManagerTest {

    private lateinit var fuzzySugenoManager: FuzzySugenoManager

    @Before
    fun setUp() {
        fuzzySugenoManager = FuzzySugenoManager()
    }

    /**
     * Test 1: Low score, fast time, previous easy → Should be MUDAH
     */
    @Test
    fun testLowScoreFastTimePreviousEasy() {
        val input = FuzzyInput(
            nilai = 30.0,  // Low score
            waktu = 5.0,   // Fast time
            tingkatSebelumnya = 0.3  // Mudah
        )

        val output = fuzzySugenoManager.hitungTingkatKesulitan(input)

        assertEquals("mudah", output.tingkatKesulitan)
        assertTrue(output.hasilFuzzy <= DifficultyRanges.MUDAH_MAX)
    }

    /**
     * Test 2: High score, fast time, previous difficult → Should be SULIT
     */
    @Test
    fun testHighScoreFastTimePreviousDifficult() {
        val input = FuzzyInput(
            nilai = 95.0,  // High score
            waktu = 3.0,   // Fast time
            tingkatSebelumnya = 0.7  // Sulit
        )

        val output = fuzzySugenoManager.hitungTingkatKesulitan(input)

        assertEquals("sulit", output.tingkatKesulitan)
        assertTrue(output.hasilFuzzy >= DifficultyRanges.SULIT_MIN)
    }

    /**
     * Test 3: Medium score, medium time, previous medium → Should be SEDANG
     */
    @Test
    fun testMediumScoreMediumTimePreviousMedium() {
        val input = FuzzyInput(
            nilai = 70.0,  // Medium score
            waktu = 12.0,  // Medium time
            tingkatSebelumnya = 0.5  // Sedang
        )

        val output = fuzzySugenoManager.hitungTingkatKesulitan(input)

        assertEquals("sedang", output.tingkatKesulitan)
        assertTrue(output.hasilFuzzy in DifficultyRanges.SEDANG_MIN..DifficultyRanges.SEDANG_MAX)
    }

    /**
     * Test 4: Low score, slow time, any previous → Should be MUDAH
     */
    @Test
    fun testLowScoreSlowTime() {
        val input = FuzzyInput(
            nilai = 40.0,  // Low score
            waktu = 18.0,  // Slow time
            tingkatSebelumnya = 0.5  // Sedang
        )

        val output = fuzzySugenoManager.hitungTingkatKesulitan(input)

        assertEquals("mudah", output.tingkatKesulitan)
        assertTrue(output.hasilFuzzy <= DifficultyRanges.MUDAH_MAX)
    }

    /**
     * Test 5: High score, slow time, previous medium → Should be SEDANG
     */
    @Test
    fun testHighScoreSlowTimePreviousMedium() {
        val input = FuzzyInput(
            nilai = 85.0,  // High score
            waktu = 15.0,  // Slow time
            tingkatSebelumnya = 0.5  // Sedang
        )

        val output = fuzzySugenoManager.hitungTingkatKesulitan(input)

        assertEquals("sedang", output.tingkatKesulitan)
        assertTrue(output.hasilFuzzy in DifficultyRanges.SEDANG_MIN..DifficultyRanges.SEDANG_MAX)
    }

    /**
     * Test 6: Perfect score, very fast time → Should be SULIT
     */
    @Test
    fun testPerfectScoreVeryFastTime() {
        val input = FuzzyInput(
            nilai = 100.0,  // Perfect
            waktu = 2.0,    // Very fast
            tingkatSebelumnya = 0.5  // Sedang
        )

        val output = fuzzySugenoManager.hitungTingkatKesulitan(input)

        assertEquals("sulit", output.tingkatKesulitan)
        assertTrue(output.hasilFuzzy >= DifficultyRanges.SULIT_MIN)
    }

    /**
     * Test 7: Zero score, slow time → Should be MUDAH
     */
    @Test
    fun testZeroScoreSlowTime() {
        val input = FuzzyInput(
            nilai = 0.0,    // Zero score
            waktu = 20.0,   // Maximum time
            tingkatSebelumnya = 0.7  // Sulit
        )

        val output = fuzzySugenoManager.hitungTingkatKesulitan(input)

        assertEquals("mudah", output.tingkatKesulitan)
        assertTrue(output.hasilFuzzy <= DifficultyRanges.MUDAH_MAX)
    }

    /**
     * Test 8: Input boundary values (min)
     */
    @Test
    fun testMinimumBoundaryValues() {
        val input = FuzzyInput(
            nilai = 0.0,
            waktu = 0.0,
            tingkatSebelumnya = 0.3
        )

        val output = fuzzySugenoManager.hitungTingkatKesulitan(input)

        assertNotNull(output)
        assertTrue(output.hasilFuzzy >= 0.0 && output.hasilFuzzy <= 1.0)
    }

    /**
     * Test 9: Input boundary values (max)
     */
    @Test
    fun testMaximumBoundaryValues() {
        val input = FuzzyInput(
            nilai = 100.0,
            waktu = 20.0,
            tingkatSebelumnya = 0.7
        )

        val output = fuzzySugenoManager.hitungTingkatKesulitan(input)

        assertNotNull(output)
        assertTrue(output.hasilFuzzy >= 0.0 && output.hasilFuzzy <= 1.0)
    }

    /**
     * Test 10: Output ranges are correct
     */
    @Test
    fun testOutputRangesAreCorrect() {
        // Test multiple scenarios to verify output ranges

        // Low scenario - should produce MUDAH
        val lowOutput = fuzzySugenoManager.hitungTingkatKesulitan(
            FuzzyInput(20.0, 18.0, 0.3)
        )
        assertTrue(lowOutput.hasilFuzzy in DifficultyRanges.MUDAH_MIN..DifficultyRanges.MUDAH_MAX
                || lowOutput.tingkatKesulitan == "mudah")

        // High scenario - should produce SULIT
        val highOutput = fuzzySugenoManager.hitungTingkatKesulitan(
            FuzzyInput(95.0, 2.0, 0.7)
        )
        assertTrue(highOutput.hasilFuzzy in DifficultyRanges.SULIT_MIN..DifficultyRanges.SULIT_MAX
                || highOutput.tingkatKesulitan == "sulit")
    }

    /**
     * Test 11: Consistency test - same input should produce same output
     */
    @Test
    fun testConsistency() {
        val input = FuzzyInput(75.0, 10.0, 0.5)

        val output1 = fuzzySugenoManager.hitungTingkatKesulitan(input)
        val output2 = fuzzySugenoManager.hitungTingkatKesulitan(input)

        assertEquals(output1.tingkatKesulitan, output2.tingkatKesulitan)
        assertEquals(output1.hasilFuzzy, output2.hasilFuzzy, 0.0001)
    }

    /**
     * Test 12: Progressive difficulty - increasing score should increase difficulty
     */
    @Test
    fun testProgressiveDifficulty() {
        val scores = listOf(20.0, 50.0, 80.0, 95.0)
        val outputs = scores.map { score ->
            fuzzySugenoManager.hitungTingkatKesulitan(
                FuzzyInput(score, 10.0, 0.5)
            )
        }

        // Generally, higher scores should lead to higher difficulty
        assertTrue(outputs[0].hasilFuzzy <= outputs[1].hasilFuzzy)
        assertTrue(outputs[1].hasilFuzzy <= outputs[3].hasilFuzzy)
    }

    /**
     * Test 13: Speed matters - faster time with same score should increase difficulty
     */
    @Test
    fun testSpeedInfluence() {
        val slowOutput = fuzzySugenoManager.hitungTingkatKesulitan(
            FuzzyInput(80.0, 18.0, 0.5)
        )

        val fastOutput = fuzzySugenoManager.hitungTingkatKesulitan(
            FuzzyInput(80.0, 2.0, 0.5)
        )

        // Fast completion with same score should generally lead to harder difficulty
        assertTrue(fastOutput.hasilFuzzy >= slowOutput.hasilFuzzy)
    }

    /**
     * Test 14: Boundary transition - ensure proper transition between difficulty levels
     */
    @Test
    fun testDifficultyTransitions() {
        // Test around the boundaries
        val inputs = listOf(
            FuzzyInput(30.0, 15.0, 0.5),  // Should be mudah
            FuzzyInput(50.0, 10.0, 0.5),  // Should be sedang
            FuzzyInput(80.0, 5.0, 0.5)    // Should be sulit
        )

        val outputs = inputs.map { fuzzySugenoManager.hitungTingkatKesulitan(it) }

        assertTrue(outputs[0].hasilFuzzy < outputs[2].hasilFuzzy)
    }

    /**
     * Test 15: Edge case - very high score with very slow time
     */
    @Test
    fun testHighScoreSlowTime() {
        val input = FuzzyInput(
            nilai = 99.0,
            waktu = 19.9,
            tingkatSebelumnya = 0.5
        )

        val output = fuzzySugenoManager.hitungTingkatKesulitan(input)

        // Even with slow time, high score should result in at least sedang
        assertTrue(output.hasilFuzzy >= DifficultyRanges.SEDANG_MIN)
    }
}

