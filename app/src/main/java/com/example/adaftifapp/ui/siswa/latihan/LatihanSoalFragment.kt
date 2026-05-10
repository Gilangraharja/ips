package com.example.adaftifapp.ui.siswa.latihan

import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.adaftifapp.R
import com.example.adaftifapp.core.utils.gone
import com.example.adaftifapp.core.utils.showErrorSnackbar
import com.example.adaftifapp.core.utils.visible
import com.example.adaftifapp.databinding.FragmentLatihanSoalBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LatihanSoalFragment : Fragment() {

    private var _binding: FragmentLatihanSoalBinding? = null
    private val binding get() = _binding!!
    private val viewModel: LatihanSoalViewModel by activityViewModels()
    private var timer: CountDownTimer? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLatihanSoalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val materiId = arguments?.getString("materi_id") ?: ""
        viewModel.mulaiLatihan(materiId)
        setupListeners()
        observeViewModel()
        startTimer()
    }

    private fun startTimer() {
        timer = object : CountDownTimer(20 * 60 * 1000L, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val minutes = millisUntilFinished / 60000
                val seconds = (millisUntilFinished % 60000) / 1000
                binding.tvTimer.text = "%02d:%02d".format(minutes, seconds)
            }
            override fun onFinish() {
                binding.tvTimer.text = "00:00"
            }
        }.start()
    }

    private fun setupListeners() {
        binding.btnPilihanA.setOnClickListener { viewModel.jawab("A") }
        binding.btnPilihanB.setOnClickListener { viewModel.jawab("B") }
        binding.btnPilihanC.setOnClickListener { viewModel.jawab("C") }
        binding.btnPilihanD.setOnClickListener { viewModel.jawab("D") }
    }

    private fun observeViewModel() {
        viewModel.loading.observe(viewLifecycleOwner) { isLoading ->
            if (isLoading) binding.progressBar.visible() else binding.progressBar.gone()
        }

        viewModel.error.observe(viewLifecycleOwner) { errorMsg ->
            errorMsg?.let { showErrorSnackbar(it) }
        }

        viewModel.soalSaatIni.observe(viewLifecycleOwner) { soal ->
            soal?.let {
                binding.tvPertanyaan.text = it.pertanyaan
                binding.btnPilihanA.text = "A. ${it.pilihanA}"
                binding.btnPilihanB.text = "B. ${it.pilihanB}"
                binding.btnPilihanC.text = "C. ${it.pilihanC}"
                binding.btnPilihanD.text = "D. ${it.pilihanD}"
            }
        }

        viewModel.indexSoal.observe(viewLifecycleOwner) { index ->
            val total = viewModel.soalList.value?.size ?: 0
            binding.tvProgress.text = "Soal ${index + 1} / $total"
            binding.progressBarSoal.max = total
            binding.progressBarSoal.progress = index + 1
        }

        viewModel.selesai.observe(viewLifecycleOwner) { isDone ->
            if (isDone) {
                timer?.cancel()
                findNavController().navigate(R.id.action_latihanSoalFragment_to_hasilLatihanFragment)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        timer?.cancel()
        _binding = null
    }
}
