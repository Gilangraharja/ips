package com.example.adaftifapp.ui.guru.laporan

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.data.model.Profile
import com.example.adaftifapp.data.model.SesiLatihan
import com.example.adaftifapp.data.repository.LatihanRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LaporanItem(
    val sesi: SesiLatihan,
    val namaSiswa: String
)

@HiltViewModel
class LaporanViewModel @Inject constructor(
    private val latihanRepo: LatihanRepository,
    private val supabase: SupabaseClient
) : ViewModel() {

    private val _laporanList = MutableLiveData<Resource<List<LaporanItem>>>()
    val laporanList: LiveData<Resource<List<LaporanItem>>> = _laporanList

    fun loadLaporan() {
        _laporanList.value = Resource.Loading
        viewModelScope.launch {
            try {
                val sesiList = latihanRepo.getAllSesiLaporan()
                val profiles = supabase.from("profiles")
                    .select { filter { eq("role", "siswa") } }
                    .decodeList<Profile>()
                val profileMap = profiles.associateBy { it.id }
                val items = sesiList.map { sesi ->
                    LaporanItem(
                        sesi = sesi,
                        namaSiswa = profileMap[sesi.siswaId]?.nama ?: "Unknown"
                    )
                }
                _laporanList.value = Resource.Success(items)
            } catch (e: Exception) {
                _laporanList.value = Resource.Error(e.message ?: "Gagal memuat laporan")
            }
        }
    }
}
