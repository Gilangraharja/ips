package com.example.adaftifapp.ui.guru.materi

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.core.utils.gone
import com.example.adaftifapp.core.utils.showErrorSnackbar
import com.example.adaftifapp.core.utils.showSnackbar
import com.example.adaftifapp.core.utils.visible
import com.example.adaftifapp.data.repository.MateriRepository
import com.example.adaftifapp.databinding.FragmentTambahEditMateriBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class TambahEditMateriFragment : Fragment() {

    private var _binding: FragmentTambahEditMateriBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MateriGuruViewModel by viewModels()

    @Inject lateinit var materiRepo: MateriRepository

    private var editId: String? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTambahEditMateriBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        editId = arguments?.getString("materi_id")
        if (editId != null) {
            binding.toolbar.title = "Edit Materi"
            loadMateriData()
        } else {
            binding.toolbar.title = "Tambah Materi"
        }

        binding.toolbar.setNavigationOnClickListener { findNavController().navigateUp() }
        binding.btnSimpan.setOnClickListener { simpan() }
        observeViewModel()
    }

    private fun loadMateriData() {
        lifecycleScope.launch {
            try {
                val materi = materiRepo.getMateriById(editId!!)
                materi?.let {
                    binding.etJudul.setText(it.judul)
                    binding.etSubBab.setText(it.subBab ?: "")
                    binding.etKonten.setText(it.konten)
                    binding.etUrutan.setText(it.urutan.toString())
                    binding.etGambarUrl.setText(it.gambarUrl ?: "")
                }
            } catch (e: Exception) {
                showErrorSnackbar("Gagal memuat data materi")
            }
        }
    }

    private fun simpan() {
        val judul = binding.etJudul.text.toString().trim()
        val subBab = binding.etSubBab.text.toString().trim().ifEmpty { null }
        val konten = binding.etKonten.text.toString().trim()
        val urutan = binding.etUrutan.text.toString().trim().toIntOrNull() ?: 0
        val gambarUrl = binding.etGambarUrl.text.toString().trim().ifEmpty { null }

        if (judul.isEmpty()) {
            binding.tilJudul.error = "Judul tidak boleh kosong"
            return
        }
        if (konten.isEmpty()) {
            binding.tilKonten.error = "Konten tidak boleh kosong"
            return
        }
        binding.tilJudul.error = null
        binding.tilKonten.error = null

        viewModel.simpanMateri(judul, subBab, konten, gambarUrl, urutan, editId)
    }

    private fun observeViewModel() {
        viewModel.saveResult.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visible()
                    binding.btnSimpan.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.gone()
                    showSnackbar("Materi berhasil disimpan")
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
