package com.example.adaftifapp.ui.siswa.riwayat

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.adaftifapp.R
import com.example.adaftifapp.data.model.SesiLatihan
import com.example.adaftifapp.databinding.ItemRiwayatBinding

class RiwayatAdapter : ListAdapter<SesiLatihan, RiwayatAdapter.ViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRiwayatBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemRiwayatBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(sesi: SesiLatihan) {
            binding.tvNilai.text = "Nilai: %.0f".format(sesi.nilai)
            binding.tvBenar.text = "${sesi.jumlahBenar}/${sesi.totalSoal} benar"
            binding.tvWaktu.text = "%.1f menit".format(sesi.waktuPengerjaanMenit)
            binding.tvKesulitan.text = sesi.tingkatKesulitanOutput.replaceFirstChar { it.uppercase() }
            val colorRes = when (sesi.tingkatKesulitanOutput) {
                "mudah" -> R.color.mudah_hijau
                "sedang" -> R.color.sedang_kuning
                else -> R.color.sulit_merah
            }
            binding.tvKesulitan.setTextColor(ContextCompat.getColor(binding.root.context, colorRes))
            binding.tvTanggal.text = sesi.tanggal.take(10)
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<SesiLatihan>() {
        override fun areItemsTheSame(oldItem: SesiLatihan, newItem: SesiLatihan) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: SesiLatihan, newItem: SesiLatihan) = oldItem == newItem
    }
}
