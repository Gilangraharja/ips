package com.example.adaftifapp.ui.siswa.riwayat

import android.graphics.Color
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
import com.example.adaftifapp.core.utils.visible
import com.example.adaftifapp.databinding.FragmentRiwayatNilaiBinding
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RiwayatNilaiFragment : Fragment() {

    private var _binding: FragmentRiwayatNilaiBinding? = null
    private val binding get() = _binding!!
    private val viewModel: RiwayatViewModel by viewModels()
    private lateinit var adapter: RiwayatAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRiwayatNilaiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = RiwayatAdapter()
        binding.rvRiwayat.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRiwayat.adapter = adapter
        binding.toolbar.setNavigationOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
        observeViewModel()
        viewModel.loadRiwayat()
    }

    private fun setupChart(values: List<Float>) {
        if (values.isEmpty()) {
            binding.lineChart.gone()
            return
        }
        binding.lineChart.visible()
        val entries = values.mapIndexed { i, v -> Entry(i.toFloat(), v) }
        val dataSet = LineDataSet(entries, "Nilai").apply {
            color = Color.parseColor("#C62828")
            valueTextColor = Color.BLACK
            lineWidth = 2f
            setCircleColor(Color.parseColor("#C62828"))
            circleRadius = 4f
            setDrawFilled(true)
            fillColor = Color.parseColor("#FFCDD2")
        }
        binding.lineChart.apply {
            data = LineData(dataSet)
            description.isEnabled = false
            xAxis.position = XAxis.XAxisPosition.BOTTOM
            axisRight.isEnabled = false
            axisLeft.axisMinimum = 0f
            axisLeft.axisMaximum = 100f
            animateX(500)
            invalidate()
        }
    }

    private fun observeViewModel() {
        viewModel.riwayatList.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.visible()
                is Resource.Success -> {
                    binding.progressBar.gone()
                    adapter.submitList(resource.data)
                    setupChart(resource.data.reversed().map { it.nilai })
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
