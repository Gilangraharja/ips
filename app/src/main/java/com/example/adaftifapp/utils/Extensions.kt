package com.example.adaftifapp.utils

import java.util.UUID

object IdGenerator {
    fun generateId(): String {
        return UUID.randomUUID().toString()
    }

    fun generateMateriId(): String {
        return "materi_${System.currentTimeMillis()}_${(0..9999).random()}"
    }

    fun generateSoalId(): String {
        return "soal_${System.currentTimeMillis()}_${(0..9999).random()}"
    }

    fun generateHasilKuisId(): String {
        return "hasil_${System.currentTimeMillis()}_${(0..9999).random()}"
    }

    fun generateSessionId(): String {
        return "session_${System.currentTimeMillis()}_${UUID.randomUUID()}"
    }
}

// Extension functions
fun Double.toPercentage(): String {
    return String.format("%.1f%%", this)
}

fun Int.toGrade(): String {
    return when {
        this >= 90 -> "A"
        this >= 80 -> "B"
        this >= 70 -> "C"
        this >= 60 -> "D"
        else -> "E"
    }
}

fun Int.toGradeDescription(): String {
    return when {
        this >= 90 -> "Sangat Baik"
        this >= 80 -> "Baik"
        this >= 70 -> "Cukup"
        this >= 60 -> "Kurang"
        else -> "Sangat Kurang"
    }
}

fun Long.toFormattedTime(): String {
    val totalSeconds = this / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return String.format("%02d:%02d", minutes, seconds)
}

