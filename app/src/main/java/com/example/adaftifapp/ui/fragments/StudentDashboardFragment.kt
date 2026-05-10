package com.example.adaftifapp.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.adaftifapp.R
import com.example.adaftifapp.databinding.FragmentStudentDashboardBinding

class StudentDashboardFragment : Fragment() {

    private var _binding: FragmentStudentDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStudentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Materi card click
        binding.root.findViewById<View>(R.id.card_materi)?.setOnClickListener {
            navigateToMaterials()
        }

        // Kuis card click
        binding.root.findViewById<View>(R.id.card_kuis)?.setOnClickListener {
            navigateToQuiz()
        }

        // Riwayat card click
        binding.root.findViewById<View>(R.id.card_riwayat)?.setOnClickListener {
            navigateToHistory()
        }

        // Profil card click
        binding.root.findViewById<View>(R.id.card_profil)?.setOnClickListener {
            navigateToProfile()
        }

        binding.btnReadMaterial.setOnClickListener {
            navigateToMaterialDetail()
        }

        binding.btnLogoutStudent.setOnClickListener {
            logout()
        }
    }

    private fun navigateToMaterials() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, MaterialsListFragment())
            .addToBackStack("materials")
            .commit()
    }

    private fun navigateToQuiz() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, com.example.adaftifapp.ui.fragments.QuizFragment())
            .addToBackStack("student_quiz")
            .commit()
    }

    private fun navigateToHistory() {
        // TODO: Navigate to history
        Toast.makeText(requireContext(), "Navigasi ke riwayat nilai", Toast.LENGTH_SHORT).show()
    }

    private fun navigateToProfile() {
        // TODO: Navigate to profile
        Toast.makeText(requireContext(), "Navigasi ke profil", Toast.LENGTH_SHORT).show()
    }

    private fun navigateToMaterialDetail() {
        // TODO: Navigate to material detail
        Toast.makeText(requireContext(), "Navigasi ke detail materi", Toast.LENGTH_SHORT).show()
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


