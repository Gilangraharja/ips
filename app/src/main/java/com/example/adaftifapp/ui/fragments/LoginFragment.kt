package com.example.adaftifapp.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.adaftifapp.R
import com.example.adaftifapp.databinding.FragmentLoginBinding
import com.example.adaftifapp.domain.models.UserRole

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private var selectedRole: UserRole = UserRole.SISWA

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRoleSpinner()
        setupClickListeners()
    }

    private fun setupRoleSpinner() {
        val roles = arrayOf("Siswa", "Guru")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, roles)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerRole.adapter = adapter

        binding.spinnerRole.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedRole = if (position == 0) UserRole.SISWA else UserRole.GURU
                updateUIBasedOnRole()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun updateUIBasedOnRole() {
        if (selectedRole == UserRole.SISWA) {
            binding.tvRegister.visibility = View.VISIBLE
        } else {
            binding.tvRegister.visibility = View.GONE
        }
    }

    private fun setupClickListeners() {
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Harap isi email dan password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Mock login - in real app, authenticate with backend
            if (selectedRole == UserRole.SISWA) {
                navigateToStudentDashboard()
            } else {
                navigateToTeacherDashboard()
            }
        }

        binding.tvRegister.setOnClickListener {
            // Navigate to register screen
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, RegisterFragment())
                .addToBackStack("register")
                .commit()
        }
    }

    private fun navigateToStudentDashboard() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, StudentDashboardFragment())
            .addToBackStack("student_dashboard")
            .commit()
    }

    private fun navigateToTeacherDashboard() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, TeacherDashboardFragment())
            .addToBackStack("teacher_dashboard")
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


