package com.example.adaftifapp.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.adaftifapp.domain.models.Materi
import com.example.adaftifapp.domain.repositories.MateriRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

data class MateriListState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val materis: List<Materi> = emptyList(),
    val kategori: String = "",
    val filterTingkat: String = ""
)

data class MateriDetailState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val materi: Materi? = null
)

@HiltViewModel
class MaterialViewModel @Inject constructor(
    private val materiRepository: MateriRepository
) : ViewModel() {

    private val _materiListState = MutableStateFlow(MateriListState())
    val materiListState: StateFlow<MateriListState> = _materiListState.asStateFlow()

    private val _materiDetailState = MutableStateFlow(MateriDetailState())
    val materiDetailState: StateFlow<MateriDetailState> = _materiDetailState.asStateFlow()

    private val _allKategori = MutableStateFlow<List<String>>(emptyList())
    val allKategori: StateFlow<List<String>> = _allKategori.asStateFlow()

    init {
        loadAllKategori()
    }

    fun loadAllMateri() {
        viewModelScope.launch {
            try {
                _materiListState.update { it.copy(isLoading = true) }

                materiRepository.getAllMateri().collect { materis ->
                    _materiListState.update {
                        it.copy(
                            isLoading = false,
                            materis = materis
                        )
                    }
                }
            } catch (e: Exception) {
                _materiListState.update {
                    it.copy(
                        isLoading = false,
                        error = "Error: ${e.message}"
                    )
                }
                Timber.e(e, "Error loading materi")
            }
        }
    }

    fun loadMateriByKategori(kategori: String) {
        viewModelScope.launch {
            try {
                _materiListState.update { it.copy(isLoading = true, kategori = kategori) }

                materiRepository.getMateriByKategori(kategori).collect { materis ->
                    _materiListState.update {
                        it.copy(
                            isLoading = false,
                            materis = materis,
                            kategori = kategori
                        )
                    }
                }
            } catch (e: Exception) {
                _materiListState.update {
                    it.copy(
                        isLoading = false,
                        error = "Error: ${e.message}"
                    )
                }
                Timber.e(e, "Error loading materi by kategori: $kategori")
            }
        }
    }

    fun loadMateriById(idMateri: String) {
        viewModelScope.launch {
            try {
                _materiDetailState.update { it.copy(isLoading = true) }

                val materi = materiRepository.getMateriById(idMateri)

                _materiDetailState.update {
                    it.copy(
                        isLoading = false,
                        materi = materi,
                        error = if (materi == null) "Materi tidak ditemukan" else null
                    )
                }
            } catch (e: Exception) {
                _materiDetailState.update {
                    it.copy(
                        isLoading = false,
                        error = "Error: ${e.message}"
                    )
                }
                Timber.e(e, "Error loading materi detail: $idMateri")
            }
        }
    }

    fun loadMateriByTingkat(tingkat: String) {
        viewModelScope.launch {
            try {
                _materiListState.update { it.copy(isLoading = true, filterTingkat = tingkat) }

                materiRepository.getMateriByTingkat(tingkat).collect { materis ->
                    _materiListState.update {
                        it.copy(
                            isLoading = false,
                            materis = materis,
                            filterTingkat = tingkat
                        )
                    }
                }
            } catch (e: Exception) {
                _materiListState.update {
                    it.copy(
                        isLoading = false,
                        error = "Error: ${e.message}"
                    )
                }
                Timber.e(e, "Error loading materi by tingkat: $tingkat")
            }
        }
    }

    fun searchMateri(query: String) {
        viewModelScope.launch {
            try {
                _materiListState.update { it.copy(isLoading = true) }

                val results = materiRepository.searchMateri(query)

                _materiListState.update {
                    it.copy(
                        isLoading = false,
                        materis = results
                    )
                }

                Timber.d("Search materi: $query - ${results.size} results")
            } catch (e: Exception) {
                _materiListState.update {
                    it.copy(
                        isLoading = false,
                        error = "Error: ${e.message}"
                    )
                }
                Timber.e(e, "Error searching materi: $query")
            }
        }
    }

    private fun loadAllKategori() {
        viewModelScope.launch {
            try {
                materiRepository.getAllKategori().collect { kategori ->
                    _allKategori.value = kategori
                }
            } catch (e: Exception) {
                Timber.e(e, "Error loading kategori")
            }
        }
    }

    fun clearDetail() {
        _materiDetailState.value = MateriDetailState()
    }

    fun clearList() {
        _materiListState.value = MateriListState()
    }
}

