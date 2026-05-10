package com.example.adaftifapp.ui.guru.materi

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.data.model.Materi
import com.example.adaftifapp.data.repository.AuthRepository
import com.example.adaftifapp.data.repository.MateriRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MateriGuruViewModel @Inject constructor(
    private val materiRepo: MateriRepository,
    private val authRepo: AuthRepository
) : ViewModel() {

    private val _materiList = MutableLiveData<Resource<List<Materi>>>()
    val materiList: LiveData<Resource<List<Materi>>> = _materiList

    private val _saveResult = MutableLiveData<Resource<Unit>>()
    val saveResult: LiveData<Resource<Unit>> = _saveResult

    private val _deleteResult = MutableLiveData<Resource<Unit>>()
    val deleteResult: LiveData<Resource<Unit>> = _deleteResult

    private val _uploadResult = MutableLiveData<Resource<String>>()
    val uploadResult: LiveData<Resource<String>> = _uploadResult

    fun loadMateri() {
        _materiList.value = Resource.Loading
        viewModelScope.launch {
            try {
                val list = materiRepo.getAllMateri()
                _materiList.value = Resource.Success(list)
            } catch (e: Exception) {
                _materiList.value = Resource.Error(e.message ?: "Gagal memuat materi")
            }
        }
    }

    fun simpanMateri(judul: String, subBab: String?, konten: String, gambarUrl: String?, urutan: Int, id: String? = null) {
        _saveResult.value = Resource.Loading
        viewModelScope.launch {
            try {
                val profile = authRepo.getCurrentProfile()
                val materi = Materi(
                    id = id ?: "",
                    judul = judul,
                    subBab = subBab,
                    konten = konten,
                    gambarUrl = gambarUrl,
                    urutan = urutan,
                    createdBy = profile?.id
                )
                val result = if (id != null) {
                    materiRepo.updateMateri(materi)
                } else {
                    materiRepo.insertMateri(materi)
                }
                result.onSuccess { _saveResult.value = Resource.Success(Unit) }
                result.onFailure { _saveResult.value = Resource.Error(it.message ?: "Gagal menyimpan") }
            } catch (e: Exception) {
                _saveResult.value = Resource.Error(e.message ?: "Gagal menyimpan materi")
            }
        }
    }

    fun hapusMateri(id: String) {
        _deleteResult.value = Resource.Loading
        viewModelScope.launch {
            val result = materiRepo.deleteMateri(id)
            result.onSuccess { _deleteResult.value = Resource.Success(Unit) }
            result.onFailure { _deleteResult.value = Resource.Error(it.message ?: "Gagal menghapus") }
        }
    }

    fun uploadImage(fileName: String, bytes: ByteArray) {
        _uploadResult.value = Resource.Loading
        viewModelScope.launch {
            val result = materiRepo.uploadImage(fileName, bytes)
            result.onSuccess { _uploadResult.value = Resource.Success(it) }
            result.onFailure { _uploadResult.value = Resource.Error(it.message ?: "Gagal upload") }
        }
    }
}
