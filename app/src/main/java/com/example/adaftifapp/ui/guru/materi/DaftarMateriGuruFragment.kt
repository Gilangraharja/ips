package com.example.adaftifapp.ui.guru.materi

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.adaftifapp.R
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.core.utils.gone
import com.example.adaftifapp.core.utils.showErrorSnackbar
import com.example.adaftifapp.core.utils.visible
import com.example.adaftifapp.data.model.Materi
import com.example.adaftifapp.databinding.FragmentDaftarMateriGuruBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DaftarMateriGuruFragment : Fragment() {

    private var _binding: FragmentDaftarMateriGuruBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MateriGuruViewModel by viewModels()
    private lateinit var adapter: MateriGuruAdapter
    private var allMateri: List<Materi> = emptyList()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDaftarMateriGuruBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupListeners()
        observeViewModel()
        viewModel.loadMateri()
    }

    private fun setupRecyclerView() {
        adapter = MateriGuruAdapter(
            onEdit = { materi ->
                val bundle = Bundle().apply { putString("materi_id", materi.id) }
                findNavController().navigate(R.id.action_daftarMateriGuruFragment_to_tambahEditMateriFragment, bundle)
            },
            onDelete = { materi -> showDeleteDialog(materi) }
        )
        binding.rvMateri.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMateri.adapter = adapter
    }

    private fun setupListeners() {
        binding.fabTambah.setOnClickListener {
            findNavController().navigate(R.id.action_daftarMateriGuruFragment_to_tambahEditMateriFragment)
        }
        binding.toolbar.setNavigationOnClickListener { findNavController().navigateUp() }
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false
            override fun onQueryTextChange(newText: String?): Boolean {
                val filtered = allMateri.filter {
                    it.judul.contains(newText ?: "", ignoreCase = true)
                }
                adapter.submitList(filtered)
                return true
            }
        })
    }

    private fun showDeleteDialog(materi: Materi) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Hapus Materi")
            .setMessage("Yakin ingin menghapus \"${materi.judul}\"?")
            .setPositiveButton("Hapus") { _, _ -> viewModel.hapusMateri(materi.id) }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun observeViewModel() {
        viewModel.materiList.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.visible()
                is Resource.Success -> {
                    binding.progressBar.gone()
                    allMateri = resource.data
                    adapter.submitList(resource.data)
                    if (resource.data.isEmpty()) {
                        binding.tvEmpty.visible()
                    } else {
                        binding.tvEmpty.gone()
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.gone()
                    showErrorSnackbar(resource.message)
                }
            }
        }
        viewModel.deleteResult.observe(viewLifecycleOwner) { resource ->
            if (resource is Resource.Success) viewModel.loadMateri()
            if (resource is Resource.Error) showErrorSnackbar(resource.message)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
