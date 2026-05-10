package com.example.adaftifapp.ui.guru.siswa

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.core.utils.gone
import com.example.adaftifapp.core.utils.showErrorSnackbar
import com.example.adaftifapp.core.utils.showSnackbar
import com.example.adaftifapp.core.utils.visible
import com.example.adaftifapp.databinding.FragmentDaftarSiswaBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DaftarSiswaFragment : Fragment() {

    private var _binding: FragmentDaftarSiswaBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SiswaViewModel by viewModels()
    private lateinit var adapter: SiswaAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDaftarSiswaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        binding.toolbar.setNavigationOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
        binding.fabTambah.setOnClickListener { showTambahSiswaDialog() }
        observeViewModel()
        viewModel.loadSiswa()
    }

    private fun setupRecyclerView() {
        adapter = SiswaAdapter()
        binding.rvSiswa.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSiswa.adapter = adapter
    }

    private fun showTambahSiswaDialog() {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(com.example.adaftifapp.R.layout.dialog_tambah_siswa, null)
        val etNama = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(com.example.adaftifapp.R.id.etNamaSiswa)
        val etEmail = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(com.example.adaftifapp.R.id.etEmailSiswa)
        val etPassword = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(com.example.adaftifapp.R.id.etPasswordSiswa)
        val etKelas = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(com.example.adaftifapp.R.id.etKelasSiswa)

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Tambah Siswa Baru")
            .setView(dialogView)
            .setPositiveButton("Daftar") { _, _ ->
                val nama = etNama.text.toString().trim()
                val email = etEmail.text.toString().trim()
                val password = etPassword.text.toString().trim()
                val kelas = etKelas.text.toString().trim()
                if (nama.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                    viewModel.tambahSiswa(nama, email, password, kelas)
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun observeViewModel() {
        viewModel.siswaList.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.visible()
                is Resource.Success -> {
                    binding.progressBar.gone()
                    adapter.submitList(resource.data)
                    if (resource.data.isEmpty()) binding.tvEmpty.visible() else binding.tvEmpty.gone()
                }
                is Resource.Error -> {
                    binding.progressBar.gone()
                    showErrorSnackbar(resource.message)
                }
            }
        }
        viewModel.registerResult.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Success -> {
                    showSnackbar("Siswa berhasil didaftarkan")
                    viewModel.loadSiswa()
                }
                is Resource.Error -> showErrorSnackbar(resource.message)
                is Resource.Loading -> {}
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
