package com.example.adaftifapp.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ProgressBar
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import dagger.hilt.android.AndroidEntryPoint
import com.example.adaftifapp.R
import com.example.adaftifapp.ui.viewmodels.QuizViewModel
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import android.widget.Toast

@AndroidEntryPoint
class QuizFragment : Fragment() {

    private val viewModel: QuizViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_quiz, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvProgress = view.findViewById<TextView>(R.id.tvProgress)
        val progressBar = view.findViewById<ProgressBar>(R.id.progressBar)
        val tvQuestion = view.findViewById<TextView>(R.id.tvQuestion)
        val rgOptions = view.findViewById<RadioGroup>(R.id.rgOptions)
        val rbA = view.findViewById<RadioButton>(R.id.rbA)
        val rbB = view.findViewById<RadioButton>(R.id.rbB)
        val rbC = view.findViewById<RadioButton>(R.id.rbC)
        val rbD = view.findViewById<RadioButton>(R.id.rbD)
        val btnPrev = view.findViewById<Button>(R.id.btnPrev)
        val btnNext = view.findViewById<Button>(R.id.btnNext)
        val btnSubmit = view.findViewById<Button>(R.id.btnSubmit)

        // Start a quiz with default kategori/tingkat; adjust as needed
        viewModel.startQuiz(kategori = "nasionalisme indonesia", tingkatKesulitan = "sedang", jumlahSoal = 5)

        lifecycleScope.launch {
            viewModel.quizState.collect { state ->
                // Update progress
                tvProgress.text = "Soal ${state.currentQuestion + 1}/${state.totalQuestion}"
                progressBar.max = if (state.totalQuestion > 0) state.totalQuestion else 1
                progressBar.progress = state.currentQuestion + 1

                val current = viewModel.getCurrentQuestion()
                if (current != null) {
                    tvQuestion.text = current.pertanyaan
                    rbA.text = "A. ${current.opsiA}"
                    rbB.text = "B. ${current.opsiB}"
                    rbC.text = "C. ${current.opsiC}"
                    rbD.text = "D. ${current.opsiD}"

                    // Restore selected answer if present
                    val selected = state.answers[current.idSoal]
                    when (selected) {
                        "A" -> rgOptions.check(rbA.id)
                        "B" -> rgOptions.check(rbB.id)
                        "C" -> rgOptions.check(rbC.id)
                        "D" -> rgOptions.check(rbD.id)
                        else -> rgOptions.clearCheck()
                    }
                }

                // Enable/disable prev/next buttons
                btnPrev.isEnabled = state.currentQuestion > 0
                btnNext.isEnabled = state.currentQuestion < state.totalQuestion - 1
            }
        }

        lifecycleScope.launch {
            viewModel.resultState.collect { result ->
                if (!result.isLoading && result.error == null && result.nilai > 0) {
                    // Navigate to result fragment with result data
                    parentFragmentManager.beginTransaction()
                        .replace(
                            R.id.fragment_container,
                            com.example.adaftifapp.ui.fragments.QuizResultFragment.newInstance(
                                nilai = result.nilai,
                                jumlahBenar = result.jumlahBenar,
                                persentase = result.persentase,
                                waktuPengerjaan = result.waktuPengerjaan,
                                tingkatBerikutnya = result.tingkatKesulitanBerikutnya,
                                hasilFuzzy = result.hasilFuzzy
                            )
                        )
                        .addToBackStack("quiz_result")
                        .commit()
                }
            }
        }

        rgOptions.setOnCheckedChangeListener { _, checkedId ->
            val current = viewModel.getCurrentQuestion()
            current?.let {
                val answer = when (checkedId) {
                    rbA.id -> "A"
                    rbB.id -> "B"
                    rbC.id -> "C"
                    rbD.id -> "D"
                    else -> ""
                }
                if (answer.isNotEmpty()) viewModel.selectAnswer(it.idSoal, answer)
            }
        }

        btnPrev.setOnClickListener { viewModel.previousQuestion() }
        btnNext.setOnClickListener { viewModel.nextQuestion() }
        btnSubmit.setOnClickListener { viewModel.submitQuiz() }
    }
}


