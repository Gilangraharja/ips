package com.example.adaftifapp.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.adaftifapp.R
import com.example.adaftifapp.databinding.FragmentMaterialsListBinding
import com.example.adaftifapp.domain.models.Materi

class MaterialsListFragment : Fragment() {

    private var _binding: FragmentMaterialsListBinding? = null
    private val binding get() = _binding!!
    private lateinit var materialsAdapter: MaterialsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMaterialsListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        loadMaterials()
        setupClickListeners()
    }

    private fun setupRecyclerView() {
        materialsAdapter = MaterialsAdapter { material ->
            navigateToMaterialDetail(material)
        }
        binding.rvMaterials.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMaterials.adapter = materialsAdapter
    }

    private fun loadMaterials() {
        // Mock data - in real app, load from repository
        val materials = listOf(
            Materi(
                idMateri = "1",
                judul = "Penjelajahan Samudra",
                deskripsi = "Pelajari tentang penjelajahan samudra oleh bangsa Eropa",
                isiMateri = "Konten lengkap...",
                gambar = null,
                videoUrl = null,
                kategori = "Penjelajahan Samudra",
                tingkatKesulitan = "Sedang",
                createdBy = "system",
                createdAt = System.currentTimeMillis()
            ),
            Materi(
                idMateri = "2",
                judul = "Kolonialisme",
                deskripsi = "Pahami dampak kolonialisme di Indonesia",
                isiMateri = "Konten lengkap...",
                gambar = null,
                videoUrl = null,
                kategori = "Kolonialisme",
                tingkatKesulitan = "Sedang",
                createdBy = "system",
                createdAt = System.currentTimeMillis()
            ),
            Materi(
                idMateri = "3",
                judul = "Imperialisme",
                deskripsi = "Pelajari tentang imperialisme dan pengaruhnya",
                isiMateri = "Konten lengkap...",
                gambar = null,
                videoUrl = null,
                kategori = "Imperialisme",
                tingkatKesulitan = "Sulit",
                createdBy = "system",
                createdAt = System.currentTimeMillis()
            ),
            Materi(
                idMateri = "4",
                judul = "Pergerakan Nasional",
                deskripsi = "Sejarah pergerakan nasional Indonesia",
                isiMateri = "Konten lengkap...",
                gambar = null,
                videoUrl = null,
                kategori = "Pergerakan Nasional",
                tingkatKesulitan = "Sedang",
                createdBy = "system",
                createdAt = System.currentTimeMillis()
            ),
            Materi(
                idMateri = "5",
                judul = "Nasionalisme Indonesia",
                deskripsi = "Semangat nasionalisme dan jati diri bangsa",
                isiMateri = "Konten lengkap...",
                gambar = null,
                videoUrl = null,
                kategori = "Nasionalisme Indonesia",
                tingkatKesulitan = "Mudah",
                createdBy = "system",
                createdAt = System.currentTimeMillis()
            ),
            Materi(
                idMateri = "6",
                judul = "Jati Diri Bangsa",
                deskripsi = "Memahami jati diri sebagai bangsa Indonesia",
                isiMateri = "Konten lengkap...",
                gambar = null,
                videoUrl = null,
                kategori = "Jati Diri Bangsa",
                tingkatKesulitan = "Mudah",
                createdBy = "system",
                createdAt = System.currentTimeMillis()
            )
        )
        materialsAdapter.submitList(materials)
    }

    private fun setupClickListeners() {
        binding.btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    private fun navigateToMaterialDetail(material: Materi) {
        val fragment = MaterialDetailFragment.newInstance(material)
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack("material_detail")
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}