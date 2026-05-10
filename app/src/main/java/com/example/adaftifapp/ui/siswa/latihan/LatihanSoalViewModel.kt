package com.example.adaftifapp.ui.siswa.latihan

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.adaftifapp.core.utils.FuzzySugenoCalculator
import com.example.adaftifapp.core.utils.FuzzySugenoCalculator.toLabel
import com.example.adaftifapp.data.model.DetailJawaban
import com.example.adaftifapp.data.model.SesiLatihan
import com.example.adaftifapp.data.model.Soal
import com.example.adaftifapp.data.repository.AuthRepository
import com.example.adaftifapp.data.repository.LatihanRepository
import com.example.adaftifapp.data.repository.SoalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LatihanSoalViewModel @Inject constructor(
    private val latihanRepo: LatihanRepository,
    private val soalRepo: SoalRepository,
    private val authRepo: AuthRepository
) : ViewModel() {

    private val SOAL_PER_SESI = 10

    val soalList = MutableLiveData<List<Soal>>()
    val soalSaatIni = MutableLiveData<Soal>()
    val indexSoal = MutableLiveData(0)
    val hasilFuzzy = MutableLiveData<FuzzySugenoCalculator.HasilFuzzy>()
    val selesai = MutableLiveData(false)
    val loading = MutableLiveData(false)
    val error = MutableLiveData<String?>()

    private val _hasilNilai = MutableLiveData<Float>()
    val hasilNilai: LiveData<Float> = _hasilNilai

    private val _jumlahBenar = MutableLiveData<Int>()
    val jumlahBenar: LiveData<Int> = _jumlahBenar

    private val _totalSoal = MutableLiveData<Int>()
    val totalSoal: LiveData<Int> = _totalSoal

    private val _waktuMenit = MutableLiveData<Float>()
    val waktuMenit: LiveData<Float> = _waktuMenit

    private val jawabanSiswa = mutableListOf<DetailJawaban>()
    private var waktuMulai = 0L
    private var materiId = ""
    private var kesulitanAwal = FuzzySugenoCalculator.TingkatKesulitan.SEDANG

    fun mulaiLatihan(materiId: String) {
        this.materiId = materiId
        waktuMulai = System.currentTimeMillis()
        loading.value = true
        viewModelScope.launch {
            try {
                val profile = authRepo.getCurrentProfile()
                val sesiTerakhir = profile?.let {
                    latihanRepo.getSesiTerakhir(it.id, materiId)
                }
                kesulitanAwal = sesiTerakhir?.let {
                    FuzzySugenoCalculator.fromString(it.tingkatKesulitanOutput)
                } ?: FuzzySugenoCalculator.TingkatKesulitan.SEDANG

                val soal = soalRepo.getSoalByKesulitan(
                    materiId, kesulitanAwal.toLabel(), SOAL_PER_SESI
                ).shuffled().take(SOAL_PER_SESI)

                soalList.value = soal
                soalSaatIni.value = soal.firstOrNull()
                loading.value = false
            } catch (e: Exception) {
                loading.value = false
                error.value = e.message ?: "Gagal memuat soal"
            }
        }
    }

    fun jawab(jawaban: String) {
        val soal = soalSaatIni.value ?: return
        val benar = jawaban == soal.jawabanBenar
        jawabanSiswa.add(
            DetailJawaban(
                soalId = soal.id,
                jawabanSiswa = jawaban,
                benar = benar
            )
        )

        val next = (indexSoal.value ?: 0) + 1
        val list = soalList.value ?: return

        if (next < list.size) {
            indexSoal.value = next
            soalSaatIni.value = list[next]
        } else {
            selesaiLatihan()
        }
    }

    private fun selesaiLatihan() {
        viewModelScope.launch {
            val waktuMenitVal = (System.currentTimeMillis() - waktuMulai) / 60000f
            val jumlahBenarVal = jawabanSiswa.count { it.benar }
            val total = jawabanSiswa.size
            val nilai = if (total > 0) (jumlahBenarVal.toFloat() / total) * 100f else 0f

            val hasil = FuzzySugenoCalculator.hitung(
                nilai = nilai,
                waktuMenit = waktuMenitVal,
                kesulitanSebelumnya = kesulitanAwal
            )
            hasilFuzzy.value = hasil
            _hasilNilai.value = nilai
            _jumlahBenar.value = jumlahBenarVal
            _totalSoal.value = total
            _waktuMenit.value = waktuMenitVal

            try {
                val profile = authRepo.getCurrentProfile() ?: return@launch
                val sesi = SesiLatihan(
                    siswaId = profile.id,
                    materiId = materiId,
                    nilai = nilai,
                    waktuPengerjaanMenit = waktuMenitVal,
                    tingkatKesulitanAwal = kesulitanAwal.toLabel(),
                    outputFuzzyZ = hasil.nilaiZ,
                    tingkatKesulitanOutput = hasil.kategori.toLabel(),
                    totalSoal = total,
                    jumlahBenar = jumlahBenarVal
                )
                val sesiResult = latihanRepo.simpanSesi(sesi)
                val sesiId = sesiResult.getOrNull() ?: ""
                if (sesiId.isNotEmpty()) {
                    val detail = jawabanSiswa.map { it.copy(sesiId = sesiId) }
                    latihanRepo.simpanDetailJawaban(detail)
                }
            } catch (_: Exception) { }

            selesai.value = true
        }
    }
}
