package com.example.adaftifapp.ui.guru.soal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.adaftifapp.R
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.core.utils.gone
import com.example.adaftifapp.core.utils.showErrorSnackbar
import com.example.adaftifapp.core.utils.visible
import com.example.adaftifapp.data.model.Soal
import com.example.adaftifapp.databinding.FragmentDaftarSoalBinding
import com.google.android.material.chip.Chip
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DaftarSoalFragment : Fragment() {

    private var _binding: FragmentDaftarSoalBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SoalViewModel by viewModels()
    private lateinit var adapter: SoalAdapter
    private var allSoal: List<Soal> = emptyList()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDaftarSoalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupListeners()
        observeViewModel()
        viewModel.loadSoal()
    }

    private fun setupRecyclerView() {
        adapter = SoalAdapter(
            onEdit = { soal ->
                val bundle = Bundle().apply { putString("soal_id", soal.id) }
                findNavController().navigate(R.id.action_daftarSoalFragment_to_tambahEditSoalFragment, bundle)
            },
            onDelete = { soal -> showDeleteDialog(soal) }
        )
        binding.rvSoal.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSoal.adapter = adapter
    }

    private fun setupListeners() {
        binding.fabTambah.setOnClickListener {
            findNavController().navigate(R.id.action_daftarSoalFragment_to_tambahEditSoalFragment)
        }
        binding.toolbar.setNavigationOnClickListener { findNavController().navigateUp() }

        binding.chipGroupFilter.setOnCheckedStateChangeListener { group, checkedIds ->
            if (checkedIds.isEmpty()) {
                adapter.submitList(allSoal)
            } else {
                val chip = group.findViewById<Chip>(checkedIds.first())
                val filter = chip?.text?.toString()?.lowercase() ?: ""
                adapter.submitList(allSoal.filter { it.tingkatKesulitan == filter })
            }
        }
    }

    private fun showDeleteDialog(soal: Soal) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Hapus Soal")
            .setMessage("Yakin ingin menghapus soal ini?")
            .setPositiveButton("Hapus") { _, _ -> viewModel.hapusSoal(soal.id) }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun observeViewModel() {
        viewModel.soalList.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.visible()
                is Resource.Success -> {
                    binding.progressBar.gone()
                    allSoal = resource.data
                    adapter.submitList(resource.data)
                    if (resource.data.isEmpty()) binding.tvEmpty.visible() else binding.tvEmpty.gone()
                }
                is Resource.Error -> {
                    binding.progressBar.gone()
                    showErrorSnackbar(resource.message)
                }
            }
        }
        viewModel.deleteResult.observe(viewLifecycleOwner) { resource ->
            if (resource is Resource.Success) viewModel.loadSoal()
            if (resource is Resource.Error) showErrorSnackbar(resource.message)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
