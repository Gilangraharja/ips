package com.example.adaftifapp.ui.guru.materi

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.adaftifapp.data.model.Materi
import com.example.adaftifapp.databinding.ItemMateriGuruBinding

class MateriGuruAdapter(
    private val onEdit: (Materi) -> Unit,
    private val onDelete: (Materi) -> Unit
) : ListAdapter<Materi, MateriGuruAdapter.ViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMateriGuruBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(
        private val binding: ItemMateriGuruBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(materi: Materi) {
            binding.tvJudul.text = materi.judul
            binding.tvSubBab.text = materi.subBab ?: "-"
            binding.tvUrutan.text = "Urutan: ${materi.urutan}"
            binding.btnEdit.setOnClickListener { onEdit(materi) }
            binding.btnHapus.setOnClickListener { onDelete(materi) }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Materi>() {
        override fun areItemsTheSame(oldItem: Materi, newItem: Materi) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Materi, newItem: Materi) = oldItem == newItem
    }
}
