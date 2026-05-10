package com.example.adaftifapp.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.adaftifapp.databinding.FragmentMaterialDetailBinding
import com.example.adaftifapp.domain.models.Materi

class MaterialDetailFragment : Fragment() {

    private var _binding: FragmentMaterialDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var material: Materi

    companion object {
        private const val ARG_MATERIAL = "material"

        fun newInstance(material: Materi): MaterialDetailFragment {
            val fragment = MaterialDetailFragment()
            val args = Bundle()
            args.putParcelable(ARG_MATERIAL, material)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            material = it.getParcelable(ARG_MATERIAL)!!
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMaterialDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        displayMaterial()
        setupClickListeners()
    }

    private fun displayMaterial() {
        binding.tvTitle.text = material.judul
        binding.tvContent.text = material.isiMateri
        binding.tvDifficulty.text = "Tingkat Kesulitan: ${material.tingkatKesulitan}"

        // Set difficulty color
        val color = when (material.tingkatKesulitan) {
            "Mudah" -> "#4CAF50"
            "Sedang" -> "#FF9800"
            "Sulit" -> "#F44336"
            else -> "#666666"
        }
        binding.tvDifficulty.setTextColor(android.graphics.Color.parseColor(color))
    }

    private fun setupClickListeners() {
        binding.btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        binding.btnBookmark.setOnClickListener {
            // TODO: Toggle bookmark
        }

        binding.btnStartQuiz.setOnClickListener {
            // TODO: Navigate to quiz for this material
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}