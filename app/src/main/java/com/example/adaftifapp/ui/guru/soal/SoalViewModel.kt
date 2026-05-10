package com.example.adaftifapp.ui.guru.soal

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.data.model.Materi
import com.example.adaftifapp.data.model.Soal
import com.example.adaftifapp.data.repository.AuthRepository
import com.example.adaftifapp.data.repository.MateriRepository
import com.example.adaftifapp.data.repository.SoalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SoalViewModel @Inject constructor(
    private val soalRepo: SoalRepository,
    private val materiRepo: MateriRepository,
    private val authRepo: AuthRepository
) : ViewModel() {

    private val _soalList = MutableLiveData<Resource<List<Soal>>>()
    val soalList: LiveData<Resource<List<Soal>>> = _soalList

    private val _materiList = MutableLiveData<List<Materi>>()
    val materiList: LiveData<List<Materi>> = _materiList

    private val _saveResult = MutableLiveData<Resource<Unit>>()
    val saveResult: LiveData<Resource<Unit>> = _saveResult

    private val _deleteResult = MutableLiveData<Resource<Unit>>()
    val deleteResult: LiveData<Resource<Unit>> = _deleteResult

    fun loadSoal() {
        _soalList.value = Resource.Loading
        viewModelScope.launch {
            try {
                val list = soalRepo.getAllSoal()
                _soalList.value = Resource.Success(list)
            } catch (e: Exception) {
                _soalList.value = Resource.Error(e.message ?: "Gagal memuat soal")
            }
        }
    }

    fun loadMateriList() {
        viewModelScope.launch {
            try {
                _materiList.value = materiRepo.getAllMateri()
            } catch (_: Exception) { }
        }
    }

    fun simpanSoal(
        pertanyaan: String,
        pilihanA: String,
        pilihanB: String,
        pilihanC: String,
        pilihanD: String,
        jawabanBenar: String,
        tingkatKesulitan: String,
        materiId: String,
        penjelasan: String?,
        id: String? = null
    ) {
        _saveResult.value = Resource.Loading
        viewModelScope.launch {
            try {
                val profile = authRepo.getCurrentProfile()
                val soal = Soal(
                    id = id ?: "",
                    materiId = materiId,
                    pertanyaan = pertanyaan,
                    pilihanA = pilihanA,
                    pilihanB = pilihanB,
                    pilihanC = pilihanC,
                    pilihanD = pilihanD,
                    jawabanBenar = jawabanBenar,
                    tingkatKesulitan = tingkatKesulitan,
                    penjelasan = penjelasan,
                    createdBy = profile?.id
                )
                val result = if (id != null) {
                    soalRepo.updateSoal(soal)
                } else {
                    soalRepo.insertSoal(soal)
                }
                result.onSuccess { _saveResult.value = Resource.Success(Unit) }
                result.onFailure { _saveResult.value = Resource.Error(it.message ?: "Gagal menyimpan") }
            } catch (e: Exception) {
                _saveResult.value = Resource.Error(e.message ?: "Gagal menyimpan soal")
            }
        }
    }

    fun hapusSoal(id: String) {
        _deleteResult.value = Resource.Loading
        viewModelScope.launch {
            val result = soalRepo.deleteSoal(id)
            result.onSuccess { _deleteResult.value = Resource.Success(Unit) }
            result.onFailure { _deleteResult.value = Resource.Error(it.message ?: "Gagal menghapus") }
        }
    }
}
