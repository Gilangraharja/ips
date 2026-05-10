package com.example.adaftifapp.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.adaftifapp.domain.models.HasilKuis
import com.example.adaftifapp.domain.models.QuizSession
import com.example.adaftifapp.domain.models.Soal
import com.example.adaftifapp.domain.repositories.HasilKuisRepository
import com.example.adaftifapp.domain.repositories.SoalRepository
import com.example.adaftifapp.domain.usecases.FuzzySugenoManager
import com.example.adaftifapp.utils.IdGenerator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

data class QuizState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentQuestion: Int = 0,
    val totalQuestion: Int = 0,
    val questions: List<Soal> = emptyList(),
    val answers: Map<String, String> = emptyMap(),
    val startTime: Long = System.currentTimeMillis(),
    val sessionId: String = "",
    val kategori: String = "",
    val tingkatKesulitan: String = "sedang"
)

data class QuizResultState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val jumlahBenar: Int = 0,
    val nilai: Int = 0,
    val persentase: Double = 0.0,
    val waktuPengerjaan: Long = 0,
    val tingkatKesulitanBerikutnya: String = "sedang",
    val hasilFuzzy: Double = 0.0
)

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val soalRepository: SoalRepository,
    private val hasilKuisRepository: HasilKuisRepository,
    private val fuzzySugenoManager: FuzzySugenoManager
) : ViewModel() {

    private val _quizState = MutableStateFlow(QuizState())
    val quizState: StateFlow<QuizState> = _quizState.asStateFlow()

    private val _resultState = MutableStateFlow(QuizResultState())
    val resultState: StateFlow<QuizResultState> = _resultState.asStateFlow()

    fun startQuiz(kategori: String, tingkatKesulitan: String, jumlahSoal: Int = 10) {
        viewModelScope.launch {
            try {
                _quizState.update { it.copy(isLoading = true) }

                // Fetch soal based on kategori and tingkat
                val soals = soalRepository.getSoalByKategoriAndTingkatRandom(
                    kategori = kategori,
                    tingkat = tingkatKesulitan,
                    limit = jumlahSoal
                )

                if (soals.isEmpty()) {
                    _quizState.update {
                        it.copy(
                            isLoading = false,
                            error = "Tidak ada soal tersedia untuk kategori ini"
                        )
                    }
                    return@launch
                }

                _quizState.update {
                    it.copy(
                        isLoading = false,
                        questions = soals,
                        totalQuestion = soals.size,
                        currentQuestion = 0,
                        sessionId = IdGenerator.generateSessionId(),
                        kategori = kategori,
                        tingkatKesulitan = tingkatKesulitan,
                        startTime = System.currentTimeMillis()
                    )
                }

                Timber.d("Quiz started: $kategori - $tingkatKesulitan - ${soals.size} questions")
            } catch (e: Exception) {
                _quizState.update {
                    it.copy(
                        isLoading = false,
                        error = "Error: ${e.message}"
                    )
                }
                Timber.e(e, "Error starting quiz")
            }
        }
    }

    fun selectAnswer(questionId: String, answer: String) {
        _quizState.update { state ->
            state.copy(
                answers = state.answers.toMutableMap().apply {
                    this[questionId] = answer
                }
            )
        }
        Timber.d("Answer selected for question $questionId: $answer")
    }

    fun nextQuestion() {
        _quizState.update { state ->
            if (state.currentQuestion < state.totalQuestion - 1) {
                state.copy(currentQuestion = state.currentQuestion + 1)
            } else {
                state
            }
        }
    }

    fun previousQuestion() {
        _quizState.update { state ->
            if (state.currentQuestion > 0) {
                state.copy(currentQuestion = state.currentQuestion - 1)
            } else {
                state
            }
        }
    }

    fun submitQuiz() {
        viewModelScope.launch {
            try {
                _resultState.update { it.copy(isLoading = true) }

                val state = _quizState.value

                // Calculate correct answers
                val jumlahBenar = state.questions.count { soal ->
                    state.answers[soal.idSoal] == soal.jawabanBenar
                }

                val nilai = (jumlahBenar * 100) / state.totalQuestion
                val persentase = (jumlahBenar.toDouble() / state.totalQuestion.toDouble()) * 100
                val waktuPengerjaan = System.currentTimeMillis() - state.startTime

                // Convert to minutes for Fuzzy algorithm
                val waktuMinutes = waktuPengerjaan / 60000.0

                // Run Fuzzy Sugeno algorithm
                val fuzzyInput = com.example.adaftifapp.domain.models.FuzzyInput(
                    nilai = nilai.toDouble(),
                    waktu = waktuMinutes,
                    tingkatSebelumnya = getTingkatAsDouble(state.tingkatKesulitan)
                )

                val fuzzyOutput = fuzzySugenoManager.hitungTingkatKesulitan(fuzzyInput)

                // Save result
                val hasil = HasilKuis(
                    idHasil = IdGenerator.generateHasilKuisId(),
                    uidSiswa = "", // Will be set from current user
                    jumlahSoal = state.totalQuestion,
                    jumlahBenar = jumlahBenar,
                    nilai = nilai,
                    waktuPengerjaan = waktuPengerjaan,
                    tingkatKesulitanSebelumnya = state.tingkatKesulitan,
                    tingkatKesulitanSekarang = fuzzyOutput.tingkatKesulitan,
                    hasilFuzzy = fuzzyOutput.hasilFuzzy,
                    kategori = state.kategori
                )

                hasilKuisRepository.insertHasil(hasil)

                _resultState.update {
                    it.copy(
                        isLoading = false,
                        jumlahBenar = jumlahBenar,
                        nilai = nilai,
                        persentase = persentase,
                        waktuPengerjaan = waktuPengerjaan,
                        tingkatKesulitanBerikutnya = fuzzyOutput.tingkatKesulitan,
                        hasilFuzzy = fuzzyOutput.hasilFuzzy
                    )
                }

                Timber.d("Quiz submitted: Score=$nilai, Time=$waktuPengerjaan ms, Difficulty=${fuzzyOutput.tingkatKesulitan}")
            } catch (e: Exception) {
                _resultState.update {
                    it.copy(
                        isLoading = false,
                        error = "Error: ${e.message}"
                    )
                }
                Timber.e(e, "Error submitting quiz")
            }
        }
    }

    fun resetQuiz() {
        _quizState.value = QuizState()
        _resultState.value = QuizResultState()
    }

    private fun getTingkatAsDouble(tingkat: String): Double {
        return when (tingkat.lowercase()) {
            "mudah" -> 0.3
            "sedang" -> 0.5
            "sulit" -> 0.7
            else -> 0.5
        }
    }

    fun getCurrentQuestion(): Soal? {
        val state = _quizState.value
        return if (state.currentQuestion < state.questions.size) {
            state.questions[state.currentQuestion]
        } else {
            null
        }
    }

    fun getProgress(): Float {
        val state = _quizState.value
        return if (state.totalQuestion > 0) {
            (state.currentQuestion + 1).toFloat() / state.totalQuestion.toFloat()
        } else {
            0f
        }
    }
}

