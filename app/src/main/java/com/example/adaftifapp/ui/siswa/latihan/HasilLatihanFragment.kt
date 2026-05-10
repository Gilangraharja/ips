package com.example.adaftifapp.ui.siswa.latihan

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.adaftifapp.R
import com.example.adaftifapp.core.utils.FuzzySugenoCalculator
import com.example.adaftifapp.core.utils.FuzzySugenoCalculator.toLabel
import com.example.adaftifapp.databinding.FragmentHasilLatihanBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HasilLatihanFragment : Fragment() {

    private var _binding: FragmentHasilLatihanBinding? = null
    private val binding get() = _binding!!
    private val viewModel: LatihanSoalViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHasilLatihanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.hasilNilai.observe(viewLifecycleOwner) { nilai ->
            binding.tvNilai.text = "%.0f".format(nilai)
        }

        viewModel.jumlahBenar.observe(viewLifecycleOwner) { benar ->
            val total = viewModel.totalSoal.value ?: 0
            binding.tvBenarTotal.text = "$benar / $total benar"
        }

        viewModel.waktuMenit.observe(viewLifecycleOwner) { waktu ->
            binding.tvWaktu.text = "Waktu: %.1f menit".format(waktu)
        }

        viewModel.hasilFuzzy.observe(viewLifecycleOwner) { hasil ->
            val label = hasil.kategori.toLabel().replaceFirstChar { it.uppercase() }
            binding.tvKesulitanBerikutnya.text = "Tingkat Kesulitan Berikutnya: $label"
            binding.tvNilaiZ.text = "Nilai Z (Fuzzy): %.3f".format(hasil.nilaiZ)

            val colorRes = when (hasil.kategori) {
                FuzzySugenoCalculator.TingkatKesulitan.MUDAH -> R.color.mudah_hijau
                FuzzySugenoCalculator.TingkatKesulitan.SEDANG -> R.color.sedang_kuning
                FuzzySugenoCalculator.TingkatKesulitan.SULIT -> R.color.sulit_merah
            }
            binding.badgeKesulitan.setBackgroundColor(ContextCompat.getColor(requireContext(), colorRes))
            binding.badgeKesulitan.text = label
        }

        binding.btnKembali.setOnClickListener {
            findNavController().popBackStack(R.id.dashboardSiswaFragment, false)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
