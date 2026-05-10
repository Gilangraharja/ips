package com.example.adaftifapp.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.adaftifapp.R
import com.example.adaftifapp.databinding.FragmentTeacherDashboardBinding

class TeacherDashboardFragment : Fragment() {

    private var _binding: FragmentTeacherDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTeacherDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.btnTambahMateri.setOnClickListener {
            navigateToAddMaterial()
        }

        binding.btnTambahSoal.setOnClickListener {
            navigateToAddQuestion()
        }

        binding.btnMonitoring.setOnClickListener {
            navigateToMonitoring()
        }

        binding.btnLogoutTeacher.setOnClickListener {
            logout()
        }
    }

    private fun navigateToAddMaterial() {
        // TODO: Navigate to add material screen
        Toast.makeText(requireContext(), "Navigasi ke tambah materi", Toast.LENGTH_SHORT).show()
    }

    private fun navigateToAddQuestion() {
        // TODO: Navigate to add question screen
        Toast.makeText(requireContext(), "Navigasi ke tambah soal", Toast.LENGTH_SHORT).show()
    }

    private fun navigateToMonitoring() {
        // TODO: Navigate to monitoring screen
        Toast.makeText(requireContext(), "Navigasi ke monitoring siswa", Toast.LENGTH_SHORT).show()
    }

    private fun logout() {
        parentFragmentManager.popBackStack(null, androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE)
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, LoginFragment())
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


