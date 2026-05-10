package com.example.adaftifapp.ui.fragments

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.adaftifapp.databinding.ItemMaterialBinding
import com.example.adaftifapp.domain.models.Materi

class MaterialsAdapter(private val onItemClick: (Materi) -> Unit) :
    ListAdapter<Materi, MaterialsAdapter.MaterialViewHolder>(MaterialDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MaterialViewHolder {
        val binding = ItemMaterialBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return MaterialViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MaterialViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class MaterialViewHolder(private val binding: ItemMaterialBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(position))
                }
            }
        }

        fun bind(material: Materi) {
            binding.tvTitle.text = material.judul
            binding.tvDescription.text = material.deskripsi
            binding.tvDifficulty.text = "Tingkat: ${material.tingkatKesulitan}"

            // Set difficulty color
            val color = when (material.tingkatKesulitan) {
                "Mudah" -> "#4CAF50"
                "Sedang" -> "#FF9800"
                "Sulit" -> "#F44336"
                else -> "#666666"
            }
            binding.tvDifficulty.setTextColor(android.graphics.Color.parseColor(color))
        }
    }

    class MaterialDiffCallback : DiffUtil.ItemCallback<Materi>() {
        override fun areItemsTheSame(oldItem: Materi, newItem: Materi): Boolean {
            return oldItem.idMateri == newItem.idMateri
        }

        override fun areContentsTheSame(oldItem: Materi, newItem: Materi): Boolean {
            return oldItem == newItem
        }
    }
}