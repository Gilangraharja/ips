package com.example.adaftifapp.ui.siswa.dashboard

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
import com.example.adaftifapp.databinding.FragmentDashboardSiswaBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DashboardSiswaFragment : Fragment() {

    private var _binding: FragmentDashboardSiswaBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DashboardSiswaViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDashboardSiswaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupNavigation()
        observeViewModel()
        viewModel.loadDashboard()
    }

    private fun setupNavigation() {
        binding.cardMateri.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardSiswaFragment_to_daftarMateriSiswaFragment)
        }
        binding.cardRiwayat.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardSiswaFragment_to_riwayatNilaiFragment)
        }
        binding.btnLogout.setOnClickListener {
            viewModel.logout()
            findNavController().navigate(R.id.action_dashboardSiswaFragment_to_loginFragment)
        }
    }

    private fun observeViewModel() {
        viewModel.dashboardData.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.visible()
                is Resource.Success -> {
                    binding.progressBar.gone()
                    val data = resource.data
                    binding.tvNamaSiswa.text = "Halo, ${data.nama}!"
                    binding.tvSkorTerakhir.text = if (data.skorTerakhir >= 0) "%.0f".format(data.skorTerakhir) else "-"
                    binding.tvKesulitanAktif.text = data.kesulitanAktif.replaceFirstChar { it.uppercase() }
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
