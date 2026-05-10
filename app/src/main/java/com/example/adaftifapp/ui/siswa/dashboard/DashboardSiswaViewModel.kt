package com.example.adaftifapp.ui.siswa.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.adaftifapp.core.session.UserPreferences
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.data.repository.AuthRepository
import com.example.adaftifapp.data.repository.LatihanRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DashboardSiswaData(
    val nama: String = "",
    val skorTerakhir: Float = -1f,
    val kesulitanAktif: String = "sedang"
)

@HiltViewModel
class DashboardSiswaViewModel @Inject constructor(
    private val authRepo: AuthRepository,
    private val latihanRepo: LatihanRepository,
    private val userPreferences: UserPreferences
) : ViewModel() {

    private val _dashboardData = MutableLiveData<Resource<DashboardSiswaData>>()
    val dashboardData: LiveData<Resource<DashboardSiswaData>> = _dashboardData

    fun loadDashboard() {
        _dashboardData.value = Resource.Loading
        viewModelScope.launch {
            try {
                val profile = authRepo.getCurrentProfile()
                val riwayat = profile?.let { latihanRepo.getRiwayatSiswa(it.id) } ?: emptyList()
                val lastSesi = riwayat.firstOrNull()

                _dashboardData.value = Resource.Success(
                    DashboardSiswaData(
                        nama = profile?.nama ?: "",
                        skorTerakhir = lastSesi?.nilai ?: -1f,
                        kesulitanAktif = lastSesi?.tingkatKesulitanOutput ?: "sedang"
                    )
                )
            } catch (e: Exception) {
                _dashboardData.value = Resource.Error(e.message ?: "Gagal memuat data")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepo.logout()
            userPreferences.clearSession()
        }
    }
}
