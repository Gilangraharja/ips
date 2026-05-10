package com.example.adaftifapp.ui.screens.teacher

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
fun TeacherDashboardScreen(navController: NavHostController? = null) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Dashboard Guru",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Pantau progres siswa, kelola materi, dan siapkan soal adaptif dengan cepat.",
            style = MaterialTheme.typography.bodyMedium
        )

        StatCard(title = "Total Siswa", value = "128")
        StatCard(title = "Materi", value = "6")
        StatCard(title = "Soal", value = "54")
        StatCard(title = "Rata-rata Kelas", value = "84")

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Statistik Hari Ini", style = MaterialTheme.typography.titleMedium)
                Text(text = "• 18 siswa aktif belajar")
                Text(text = "• 12 kuis selesai dikerjakan")
                Text(text = "• Rekomendasi kesulitan dominan: Sedang")
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Kelola Konten", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { }) { Text("Tambah Materi") }
                    OutlinedButton(onClick = { }) { Text("Tambah Soal") }
                }
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Monitoring", style = MaterialTheme.typography.titleMedium)
                Text(text = "Lihat perkembangan nilai dan tingkat kesulitan terakhir siswa melalui halaman laporan.")
            }
        }
    }
}

@Composable
private fun StatCard(title: String, value: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(text = title, style = MaterialTheme.typography.labelMedium)
            Text(text = value, style = MaterialTheme.typography.headlineSmall)
        }
    }
}





