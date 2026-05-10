package com.example.adaftifapp.ui.screens.student

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Suppress("UNUSED_PARAMETER")
@Composable
fun StudentDashboardScreen(navController: NavHostController? = null) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Dashboard Siswa",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Selamat belajar! Lanjutkan materi dan kuis adaptif untuk meningkatkan hasilmu.",
            style = MaterialTheme.typography.bodyMedium
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Progress Belajar", style = MaterialTheme.typography.titleMedium)
                Text(text = "72% materi telah dipelajari")
                Text(text = "Nilai terakhir: 86")
                Text(text = "Tingkat kesulitan saat ini: Sedang")
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Materi Terbaru", style = MaterialTheme.typography.titleMedium)
                Text(text = "Nasionalisme Indonesia")
                Text(text = "Pelajari semangat kebangsaan, Sumpah Pemuda, dan peran organisasi pergerakan nasional.")
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Aksi Cepat", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { }) {
                        Text("Mulai Kuis")
                    }
                    OutlinedButton(onClick = { }) {
                        Text("Lihat Riwayat")
                    }
                }
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(text = "Tips Hari Ini", style = MaterialTheme.typography.titleMedium)
                Text(text = "• Baca 1 materi sebelum kuis")
                Text(text = "• Fokus pada topik Nasionalisme Indonesia")
                Text(text = "• Ulangi soal yang masih salah")
            }
        }
    }
}



