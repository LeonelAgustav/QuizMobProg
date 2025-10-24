package com.example.quizmobprog.util

import com.google.firebase.Timestamp
import java.time.ZoneId
import java.time.format.DateTimeFormatter

fun formatTimestamp(timestamp: Timestamp): String {
    try {
        val date = timestamp.toDate()
        val localDateTime = date.toInstant()
            .atZone(ZoneId.systemDefault())
            .toLocalDateTime()

        // MM = Bulan, mm = menit
        val formatter = DateTimeFormatter.ofPattern("dd:MM:yyyy – HH:mm")
        return localDateTime.format(formatter)
    } catch (e: Exception) {
        e.printStackTrace()
        return "Invalid Date"
    }
}