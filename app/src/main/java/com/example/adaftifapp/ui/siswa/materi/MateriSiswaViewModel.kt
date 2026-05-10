package com.example.adaftifapp.ui.siswa.materi

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.data.model.Materi
import com.example.adaftifapp.data.repository.MateriRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MateriSiswaViewModel @Inject constructor(
    private val materiRepo: MateriRepository
) : ViewModel() {

    private val _materiList = MutableLiveData<Resource<List<Materi>>>()
    val materiList: LiveData<Resource<List<Materi>>> = _materiList

    private val _materiDetail = MutableLiveData<Resource<Materi>>()
    val materiDetail: LiveData<Resource<Materi>> = _materiDetail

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

    fun loadMateriDetail(id: String) {
        _materiDetail.value = Resource.Loading
        viewModelScope.launch {
            try {
                val materi = materiRepo.getMateriById(id)
                if (materi != null) {
                    _materiDetail.value = Resource.Success(materi)
                } else {
                    _materiDetail.value = Resource.Error("Materi tidak ditemukan")
                }
            } catch (e: Exception) {
                _materiDetail.value = Resource.Error(e.message ?: "Gagal memuat materi")
            }
        }
    }
}
