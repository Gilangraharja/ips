package com.example.adaftifapp.ui.guru.laporan

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.adaftifapp.R
import com.example.adaftifapp.databinding.ItemLaporanBinding

class LaporanAdapter : ListAdapter<LaporanItem, LaporanAdapter.ViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemLaporanBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemLaporanBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: LaporanItem) {
            binding.tvNamaSiswa.text = item.namaSiswa
            binding.tvNilai.text = "Nilai: %.0f".format(item.sesi.nilai)
            binding.tvBenar.text = "${item.sesi.jumlahBenar}/${item.sesi.totalSoal}"
            binding.tvKesulitan.text = item.sesi.tingkatKesulitanOutput.replaceFirstChar { it.uppercase() }
            val colorRes = when (item.sesi.tingkatKesulitanOutput) {
                "mudah" -> R.color.mudah_hijau
                "sedang" -> R.color.sedang_kuning
                else -> R.color.sulit_merah
            }
            binding.tvKesulitan.setTextColor(ContextCompat.getColor(binding.root.context, colorRes))
            binding.tvWaktu.text = "%.1f menit".format(item.sesi.waktuPengerjaanMenit)
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<LaporanItem>() {
        override fun areItemsTheSame(oldItem: LaporanItem, newItem: LaporanItem) = oldItem.sesi.id == newItem.sesi.id
        override fun areContentsTheSame(oldItem: LaporanItem, newItem: LaporanItem) = oldItem == newItem
    }
}
