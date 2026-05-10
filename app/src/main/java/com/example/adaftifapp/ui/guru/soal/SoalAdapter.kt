package com.example.adaftifapp.ui.guru.soal

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.adaftifapp.R
import com.example.adaftifapp.data.model.Soal
import com.example.adaftifapp.databinding.ItemSoalBinding

class SoalAdapter(
    private val onEdit: (Soal) -> Unit,
    private val onDelete: (Soal) -> Unit
) : ListAdapter<Soal, SoalAdapter.ViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSoalBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemSoalBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(soal: Soal) {
            binding.tvPertanyaan.text = soal.pertanyaan
            binding.tvKesulitan.text = soal.tingkatKesulitan.replaceFirstChar { it.uppercase() }
            val colorRes = when (soal.tingkatKesulitan) {
                "mudah" -> R.color.mudah_hijau
                "sedang" -> R.color.sedang_kuning
                else -> R.color.sulit_merah
            }
            binding.tvKesulitan.setTextColor(ContextCompat.getColor(binding.root.context, colorRes))
            binding.btnEdit.setOnClickListener { onEdit(soal) }
            binding.btnHapus.setOnClickListener { onDelete(soal) }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Soal>() {
        override fun areItemsTheSame(oldItem: Soal, newItem: Soal) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Soal, newItem: Soal) = oldItem == newItem
    }
}
