package com.example.adaftifapp.ui.guru.siswa

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.data.model.Profile
import com.example.adaftifapp.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SiswaViewModel @Inject constructor(
    private val authRepo: AuthRepository,
    private val supabase: SupabaseClient
) : ViewModel() {

    private val _siswaList = MutableLiveData<Resource<List<Profile>>>()
    val siswaList: LiveData<Resource<List<Profile>>> = _siswaList

    private val _registerResult = MutableLiveData<Resource<Unit>>()
    val registerResult: LiveData<Resource<Unit>> = _registerResult

    fun loadSiswa() {
        _siswaList.value = Resource.Loading
        viewModelScope.launch {
            try {
                val list = supabase.from("profiles")
                    .select { filter { eq("role", "siswa") } }
                    .decodeList<Profile>()
                _siswaList.value = Resource.Success(list)
            } catch (e: Exception) {
                _siswaList.value = Resource.Error(e.message ?: "Gagal memuat data siswa")
            }
        }
    }

    fun tambahSiswa(nama: String, email: String, password: String, kelas: String) {
        _registerResult.value = Resource.Loading
        viewModelScope.launch {
            val result = authRepo.registerSiswa(nama, email, password, kelas)
            result.onSuccess { _registerResult.value = Resource.Success(Unit) }
            result.onFailure { _registerResult.value = Resource.Error(it.message ?: "Gagal mendaftarkan siswa") }
        }
    }
}
