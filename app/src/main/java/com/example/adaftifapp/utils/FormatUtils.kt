package com.example.adaftifapp.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateTimeUtils {
    fun formatToDisplayDate(timestamp: Long): String {
        return SimpleDateFormat("dd MMM yyyy", Locale("id", "ID"))
            .format(Date(timestamp))
    }

    fun formatToDisplayDateTime(timestamp: Long): String {
        return SimpleDateFormat("dd MMM yyyy HH:mm", Locale("id", "ID"))
            .format(Date(timestamp))
    }

    fun formatToDisplayTime(timestamp: Long): String {
        return SimpleDateFormat("HH:mm", Locale("id", "ID"))
            .format(Date(timestamp))
    }

    fun formatDurationMs(durationMs: Long): String {
        val minutes = durationMs / 60000
        val seconds = (durationMs % 60000) / 1000
        return String.format("%02d:%02d", minutes, seconds)
    }

    fun formatDurationMinutes(durationMs: Long): String {
        val minutes = durationMs / 60000
        return "$minutes menit"
    }
}

object NumberUtils {
    fun formatPercentage(value: Double): String {
        return String.format("%.1f%%", value)
    }

    fun formatScore(score: Int): String {
        return String.format("%d", score)
    }
}

