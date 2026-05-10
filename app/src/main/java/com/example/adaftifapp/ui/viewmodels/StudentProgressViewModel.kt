package com.example.adaftifapp.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.adaftifapp.domain.models.HasilKuis
import com.example.adaftifapp.domain.repositories.HasilKuisRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

data class StudentProgressState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val recentResults: List<HasilKuis> = emptyList(),
    val averageScore: Double = 0.0,
    val totalQuizzes: Int = 0,
    val progressByCategory: Map<String, Double> = emptyMap()
)

data class CategoryProgressState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val kategori: String = "",
    val results: List<HasilKuis> = emptyList(),
    val averageScore: Double = 0.0,
    val trend: String = "stable" // up, down, stable
)

@HiltViewModel
class StudentProgressViewModel @Inject constructor(
    private val hasilKuisRepository: HasilKuisRepository
) : ViewModel() {

    private val _progressState = MutableStateFlow(StudentProgressState())
    val progressState: StateFlow<StudentProgressState> = _progressState.asStateFlow()

    private val _categoryProgressState = MutableStateFlow(CategoryProgressState())
    val categoryProgressState: StateFlow<CategoryProgressState> = _categoryProgressState.asStateFlow()

    fun loadStudentProgress(uidSiswa: String) {
        viewModelScope.launch {
            try {
                _progressState.update { it.copy(isLoading = true) }

                // Get all results for this student
                hasilKuisRepository.getHasilBySiswa(uidSiswa).collect { results ->
                    // Calculate average
                    val averageScore = if (results.isNotEmpty()) {
                        results.map { it.nilai }.average()
                    } else {
                        0.0
                    }

                    // Group by category and calculate average per category
                    val progressByCategory = results
                        .groupBy { it.kategori }
                        .mapValues { (_, categoryResults) ->
                            categoryResults.map { it.nilai }.average()
                        }

                    _progressState.update {
                        it.copy(
                            isLoading = false,
                            recentResults = results.sortedByDescending { it.tanggal }.take(5),
                            averageScore = averageScore,
                            totalQuizzes = results.size,
                            progressByCategory = progressByCategory
                        )
                    }
                }

                Timber.d("Student progress loaded for: $uidSiswa")
            } catch (e: Exception) {
                _progressState.update {
                    it.copy(
                        isLoading = false,
                        error = "Error: ${e.message}"
                    )
                }
                Timber.e(e, "Error loading student progress")
            }
        }
    }

    fun loadCategoryProgress(uidSiswa: String, kategori: String) {
        viewModelScope.launch {
            try {
                _categoryProgressState.update { it.copy(isLoading = true, kategori = kategori) }

                hasilKuisRepository.getHasilBySiswaAndKategori(uidSiswa, kategori).collect { results ->
                    val averageScore = if (results.isNotEmpty()) {
                        results.map { it.nilai }.average()
                    } else {
                        0.0
                    }

                    // Calculate trend
                    val trend = calculateTrend(results)

                    _categoryProgressState.update {
                        it.copy(
                            isLoading = false,
                            kategori = kategori,
                            results = results.sortedByDescending { it.tanggal },
                            averageScore = averageScore,
                            trend = trend
                        )
                    }
                }

                Timber.d("Category progress loaded: $kategori")
            } catch (e: Exception) {
                _categoryProgressState.update {
                    it.copy(
                        isLoading = false,
                        error = "Error: ${e.message}"
                    )
                }
                Timber.e(e, "Error loading category progress")
            }
        }
    }

    private fun calculateTrend(results: List<HasilKuis>): String {
        if (results.size < 2) return "stable"

        val sorted = results.sortedBy { it.tanggal }
        val firstHalf = sorted.take(sorted.size / 2)
        val secondHalf = sorted.drop(sorted.size / 2)

        val avgFirst = firstHalf.map { it.nilai }.average()
        val avgSecond = secondHalf.map { it.nilai }.average()

        return when {
            avgSecond > avgFirst + 5 -> "up"
            avgSecond < avgFirst - 5 -> "down"
            else -> "stable"
        }
    }

    fun getProgressPercentage(kategori: String): Float {
        val progress = _progressState.value.progressByCategory[kategori] ?: 0.0
        return (progress.toFloat() / 100f).coerceIn(0f, 1f)
    }
}

