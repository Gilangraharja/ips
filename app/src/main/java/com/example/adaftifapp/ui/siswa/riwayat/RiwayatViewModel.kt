package com.example.adaftifapp.ui.siswa.riwayat

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.data.model.SesiLatihan
import com.example.adaftifapp.data.repository.AuthRepository
import com.example.adaftifapp.data.repository.LatihanRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RiwayatViewModel @Inject constructor(
    private val latihanRepo: LatihanRepository,
    private val authRepo: AuthRepository
) : ViewModel() {

    private val _riwayatList = MutableLiveData<Resource<List<SesiLatihan>>>()
    val riwayatList: LiveData<Resource<List<SesiLatihan>>> = _riwayatList

    fun loadRiwayat() {
        _riwayatList.value = Resource.Loading
        viewModelScope.launch {
            try {
                val profile = authRepo.getCurrentProfile()
                val list = profile?.let { latihanRepo.getRiwayatSiswa(it.id) } ?: emptyList()
                _riwayatList.value = Resource.Success(list)
            } catch (e: Exception) {
                _riwayatList.value = Resource.Error(e.message ?: "Gagal memuat riwayat")
            }
        }
    }
}
