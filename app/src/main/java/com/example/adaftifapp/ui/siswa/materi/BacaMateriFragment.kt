package com.example.adaftifapp.ui.siswa.materi

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import coil.load
import com.example.adaftifapp.R
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.core.utils.gone
import com.example.adaftifapp.core.utils.showErrorSnackbar
import com.example.adaftifapp.core.utils.visible
import com.example.adaftifapp.databinding.FragmentBacaMateriBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class BacaMateriFragment : Fragment() {

    private var _binding: FragmentBacaMateriBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MateriSiswaViewModel by viewModels()
    private var materiId: String = ""

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentBacaMateriBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        materiId = arguments?.getString("materi_id") ?: ""
        binding.toolbar.setNavigationOnClickListener { findNavController().navigateUp() }

        binding.btnMulaiLatihan.setOnClickListener {
            val bundle = Bundle().apply { putString("materi_id", materiId) }
            findNavController().navigate(R.id.action_bacaMateriFragment_to_latihanSoalFragment, bundle)
        }

        observeViewModel()
        viewModel.loadMateriDetail(materiId)
    }

    private fun observeViewModel() {
        viewModel.materiDetail.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.visible()
                is Resource.Success -> {
                    binding.progressBar.gone()
                    val materi = resource.data
                    binding.toolbar.title = materi.judul
                    binding.tvKonten.text = materi.konten
                    if (!materi.gambarUrl.isNullOrEmpty()) {
                        binding.ivGambar.visible()
                        binding.ivGambar.load(materi.gambarUrl)
                    } else {
                        binding.ivGambar.gone()
                    }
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
