package com.example.adaftifapp.ui.guru.soal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.core.utils.gone
import com.example.adaftifapp.core.utils.showErrorSnackbar
import com.example.adaftifapp.core.utils.showSnackbar
import com.example.adaftifapp.core.utils.visible
import com.example.adaftifapp.data.model.Materi
import com.example.adaftifapp.data.repository.SoalRepository
import com.example.adaftifapp.databinding.FragmentTambahEditSoalBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class TambahEditSoalFragment : Fragment() {

    private var _binding: FragmentTambahEditSoalBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SoalViewModel by viewModels()

    @Inject lateinit var soalRepo: SoalRepository

    private var editId: String? = null
    private var materiItems: List<Materi> = emptyList()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTambahEditSoalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        editId = arguments?.getString("soal_id")
        binding.toolbar.title = if (editId != null) "Edit Soal" else "Tambah Soal"
        binding.toolbar.setNavigationOnClickListener { findNavController().navigateUp() }

        setupSpinners()
        viewModel.loadMateriList()

        if (editId != null) loadSoalData()
        binding.btnSimpan.setOnClickListener { simpan() }
        observeViewModel()
    }

    private fun setupSpinners() {
        val kesulitanItems = listOf("mudah", "sedang", "sulit")
        binding.spinnerKesulitan.adapter = ArrayAdapter(
            requireContext(), android.R.layout.simple_spinner_dropdown_item, kesulitanItems
        )
        val jawabanItems = listOf("A", "B", "C", "D")
        binding.spinnerJawaban.adapter = ArrayAdapter(
            requireContext(), android.R.layout.simple_spinner_dropdown_item, jawabanItems
        )
    }

    private fun loadSoalData() {
        lifecycleScope.launch {
            try {
                val soalList = soalRepo.getAllSoal()
                val soal = soalList.find { it.id == editId }
                soal?.let {
                    binding.etPertanyaan.setText(it.pertanyaan)
                    binding.etPilihanA.setText(it.pilihanA)
                    binding.etPilihanB.setText(it.pilihanB)
                    binding.etPilihanC.setText(it.pilihanC)
                    binding.etPilihanD.setText(it.pilihanD)
                    binding.etPenjelasan.setText(it.penjelasan ?: "")
                    val kesulitanPos = listOf("mudah", "sedang", "sulit").indexOf(it.tingkatKesulitan)
                    if (kesulitanPos >= 0) binding.spinnerKesulitan.setSelection(kesulitanPos)
                    val jawabanPos = listOf("A", "B", "C", "D").indexOf(it.jawabanBenar)
                    if (jawabanPos >= 0) binding.spinnerJawaban.setSelection(jawabanPos)
                }
            } catch (e: Exception) {
                showErrorSnackbar("Gagal memuat data soal")
            }
        }
    }

    private fun simpan() {
        val pertanyaan = binding.etPertanyaan.text.toString().trim()
        val pilihanA = binding.etPilihanA.text.toString().trim()
        val pilihanB = binding.etPilihanB.text.toString().trim()
        val pilihanC = binding.etPilihanC.text.toString().trim()
        val pilihanD = binding.etPilihanD.text.toString().trim()
        val penjelasan = binding.etPenjelasan.text.toString().trim().ifEmpty { null }
        val jawabanBenar = binding.spinnerJawaban.selectedItem.toString()
        val kesulitan = binding.spinnerKesulitan.selectedItem.toString()
        val materiId = if (materiItems.isNotEmpty() && binding.spinnerMateri.selectedItemPosition >= 0) {
            materiItems[binding.spinnerMateri.selectedItemPosition].id
        } else ""

        if (pertanyaan.isEmpty() || pilihanA.isEmpty() || pilihanB.isEmpty() || pilihanC.isEmpty() || pilihanD.isEmpty()) {
            showErrorSnackbar("Semua field pertanyaan dan pilihan wajib diisi")
            return
        }

        viewModel.simpanSoal(pertanyaan, pilihanA, pilihanB, pilihanC, pilihanD, jawabanBenar, kesulitan, materiId, penjelasan, editId)
    }

    private fun observeViewModel() {
        viewModel.materiList.observe(viewLifecycleOwner) { list ->
            materiItems = list
            val titles = list.map { it.judul }
            binding.spinnerMateri.adapter = ArrayAdapter(
                requireContext(), android.R.layout.simple_spinner_dropdown_item, titles
            )
        }
        viewModel.saveResult.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visible()
                    binding.btnSimpan.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.gone()
                    showSnackbar("Soal berhasil disimpan")
                    findNavController().navigateUp()
                }
                is Resource.Error -> {
                    binding.progressBar.gone()
                    binding.btnSimpan.isEnabled = true
                    showErrorSnackbar(resource.message)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
