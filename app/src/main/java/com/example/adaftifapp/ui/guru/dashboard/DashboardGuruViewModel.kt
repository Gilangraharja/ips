package com.example.adaftifapp.ui.guru.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.adaftifapp.core.session.UserPreferences
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.data.repository.AuthRepository
import com.example.adaftifapp.data.repository.MateriRepository
import com.example.adaftifapp.data.repository.SoalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DashboardData(
    val jumlahMateri: Int = 0,
    val jumlahSoal: Int = 0,
    val jumlahSiswa: Int = 0
)

@HiltViewModel
class DashboardGuruViewModel @Inject constructor(
    private val materiRepo: MateriRepository,
    private val soalRepo: SoalRepository,
    private val authRepo: AuthRepository,
    private val userPreferences: UserPreferences,
    private val supabase: SupabaseClient
) : ViewModel() {

    private val _dashboardData = MutableLiveData<Resource<DashboardData>>()
    val dashboardData: LiveData<Resource<DashboardData>> = _dashboardData

    fun loadDashboardData() {
        _dashboardData.value = Resource.Loading
        viewModelScope.launch {
            try {
                val materiList = materiRepo.getAllMateri()
                val soalList = soalRepo.getAllSoal()
                val siswaList = supabase.from("profiles")
                    .select { filter { eq("role", "siswa") } }
                    .decodeList<com.example.adaftifapp.data.model.Profile>()

                _dashboardData.value = Resource.Success(
                    DashboardData(
                        jumlahMateri = materiList.size,
                        jumlahSoal = soalList.size,
                        jumlahSiswa = siswaList.size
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
