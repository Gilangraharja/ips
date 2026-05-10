package com.example.adaftifapp.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.adaftifapp.R

class QuizResultFragment : Fragment() {

    companion object {
        private const val ARG_NILAI = "arg_nilai"
        private const val ARG_JUMLAH_BENAR = "arg_jumlah_benar"
        private const val ARG_PERSENTASE = "arg_persentase"
        private const val ARG_WAKTU = "arg_waktu"
        private const val ARG_NEXT_TINGKAT = "arg_next_tingkat"
        private const val ARG_HASIL_FUZZY = "arg_hasil_fuzzy"

        fun newInstance(
            nilai: Int,
            jumlahBenar: Int,
            persentase: Double,
            waktuPengerjaan: Long,
            tingkatBerikutnya: String,
            hasilFuzzy: Double
        ): QuizResultFragment {
            return QuizResultFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_NILAI, nilai)
                    putInt(ARG_JUMLAH_BENAR, jumlahBenar)
                    putDouble(ARG_PERSENTASE, persentase)
                    putLong(ARG_WAKTU, waktuPengerjaan)
                    putString(ARG_NEXT_TINGKAT, tingkatBerikutnya)
                    putDouble(ARG_HASIL_FUZZY, hasilFuzzy)
                }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_quiz_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val nilai = arguments?.getInt(ARG_NILAI) ?: 0
        val jumlahBenar = arguments?.getInt(ARG_JUMLAH_BENAR) ?: 0
        val persentase = arguments?.getDouble(ARG_PERSENTASE) ?: 0.0
        val waktu = arguments?.getLong(ARG_WAKTU) ?: 0L
        val tingkatBerikutnya = arguments?.getString(ARG_NEXT_TINGKAT) ?: "-"
        val hasilFuzzy = arguments?.getDouble(ARG_HASIL_FUZZY) ?: 0.0

        view.findViewById<TextView>(R.id.tvScore).text = "Nilai: $nilai"
        view.findViewById<TextView>(R.id.tvCorrect).text = "Benar: $jumlahBenar"
        view.findViewById<TextView>(R.id.tvPercentage).text = "Persentase: ${String.format("%.1f", persentase)}%"
        view.findViewById<TextView>(R.id.tvTime).text = "Waktu: ${waktu / 1000} detik"
        view.findViewById<TextView>(R.id.tvNextDifficulty).text = "Tingkat berikutnya: $tingkatBerikutnya"
        view.findViewById<TextView>(R.id.tvFuzzy).text = "Hasil fuzzy: ${String.format("%.3f", hasilFuzzy)}"

        view.findViewById<Button>(R.id.btnCloseResult).setOnClickListener {
            // Pop back to dashboard (clear quiz fragments)
            parentFragmentManager.popBackStack("student_dashboard", 0)
            // If the above tag does not exist in backstack, just pop
            // Alternatively you may replace with StudentDashboardFragment explicitly
        }

        view.findViewById<Button>(R.id.btnReview).setOnClickListener {
            // TODO: Implement review answers flow
            parentFragmentManager.popBackStack()
        }
    }
}
