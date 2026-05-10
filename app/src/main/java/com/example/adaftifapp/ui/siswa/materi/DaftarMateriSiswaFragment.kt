package com.example.adaftifapp.ui.siswa.materi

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
import com.example.adaftifapp.databinding.FragmentDaftarMateriSiswaBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DaftarMateriSiswaFragment : Fragment() {

    private var _binding: FragmentDaftarMateriSiswaBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MateriSiswaViewModel by viewModels()
    private lateinit var adapter: MateriSiswaAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDaftarMateriSiswaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        binding.toolbar.setNavigationOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
        observeViewModel()
        viewModel.loadMateri()
    }

    private fun setupRecyclerView() {
        adapter = MateriSiswaAdapter { materi ->
            val bundle = Bundle().apply { putString("materi_id", materi.id) }
            findNavController().navigate(R.id.action_daftarMateriSiswaFragment_to_bacaMateriFragment, bundle)
        }
        binding.rvMateri.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMateri.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.materiList.observe(viewLifecycleOwner) { resource ->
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
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
