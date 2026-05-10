package com.example.adaftifapp.ui.fragments

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import android.view.Gravity
import android.widget.LinearLayout.LayoutParams

class StudentFeatureFragment : Fragment() {

    companion object {
        private const val ARG_TITLE = "title"
        private const val ARG_MESSAGE = "message"

        fun newInstance(title: String, message: String): StudentFeatureFragment {
            return StudentFeatureFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_TITLE, title)
                    putString(ARG_MESSAGE, message)
                }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(48, 64, 48, 48)
            setBackgroundColor(Color.WHITE)

            addView(TextView(context).apply {
                id = View.generateViewId()
                textSize = 24f
                setTextColor(Color.BLACK)
                textAlignment = View.TEXT_ALIGNMENT_CENTER
            }, LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT))

            addView(TextView(context).apply {
                id = View.generateViewId()
                layoutParams = LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT).apply {
                    topMargin = 24
                }
                textSize = 16f
                setTextColor(Color.parseColor("#444444"))
                gravity = Gravity.CENTER
                textAlignment = View.TEXT_ALIGNMENT_CENTER
            })

            addView(Button(context).apply {
                id = View.generateViewId()
                layoutParams = LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT).apply {
                    topMargin = 32
                }
                text = "Kembali"
            })
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val title = arguments?.getString(ARG_TITLE).orEmpty()
        val message = arguments?.getString(ARG_MESSAGE).orEmpty()

        val titleView = (view as LinearLayout).getChildAt(0) as TextView
        val messageView = view.getChildAt(1) as TextView
        val backButton = view.getChildAt(2) as Button

        titleView.text = title
        messageView.text = message
        backButton.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }
}


