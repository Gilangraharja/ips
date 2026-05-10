package com.example.adaftifapp.ui.siswa.materi

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.adaftifapp.data.model.Materi
import com.example.adaftifapp.databinding.ItemMateriSiswaBinding

class MateriSiswaAdapter(
    private val onClick: (Materi) -> Unit
) : ListAdapter<Materi, MateriSiswaAdapter.ViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMateriSiswaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemMateriSiswaBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(materi: Materi) {
            binding.tvJudul.text = materi.judul
            binding.tvSubBab.text = materi.subBab ?: ""
            if (!materi.gambarUrl.isNullOrEmpty()) {
                binding.ivGambar.load(materi.gambarUrl)
            }
            binding.root.setOnClickListener { onClick(materi) }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Materi>() {
        override fun areItemsTheSame(oldItem: Materi, newItem: Materi) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Materi, newItem: Materi) = oldItem == newItem
    }
}
