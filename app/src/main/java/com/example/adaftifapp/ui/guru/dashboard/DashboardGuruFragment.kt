package com.example.adaftifapp.ui.guru.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.adaftifapp.R
import com.example.adaftifapp.core.utils.Resource
import com.example.adaftifapp.core.utils.gone
import com.example.adaftifapp.core.utils.visible
import com.example.adaftifapp.databinding.FragmentDashboardGuruBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DashboardGuruFragment : Fragment() {

    private var _binding: FragmentDashboardGuruBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DashboardGuruViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardGuruBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupNavigation()
        observeViewModel()
        viewModel.loadDashboardData()
    }

    private fun setupNavigation() {
        binding.cardMateri.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardGuruFragment_to_daftarMateriGuruFragment)
        }
        binding.cardSoal.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardGuruFragment_to_daftarSoalFragment)
        }
        binding.cardSiswa.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardGuruFragment_to_daftarSiswaFragment)
        }
        binding.cardLaporan.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardGuruFragment_to_laporanNilaiFragment)
        }
        binding.btnLogout.setOnClickListener {
            viewModel.logout()
            findNavController().navigate(R.id.action_dashboardGuruFragment_to_loginFragment)
        }
    }

    private fun observeViewModel() {
        viewModel.dashboardData.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.visible()
                is Resource.Success -> {
                    binding.progressBar.gone()
                    val data = resource.data
                    binding.tvJumlahMateri.text = data.jumlahMateri.toString()
                    binding.tvJumlahSoal.text = data.jumlahSoal.toString()
                    binding.tvJumlahSiswa.text = data.jumlahSiswa.toString()
                }
                is Resource.Error -> {
                    binding.progressBar.gone()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
