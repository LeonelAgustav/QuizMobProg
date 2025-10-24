package com.example.quizmobprog.data

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

data class Task(
    @DocumentId
    val id: String? = null, // ID unik dari Firestore
    val name: String = "",
    val timestamp: Timestamp = Timestamp.now(), // Waktu kegiatan
    val completed: Boolean = false, // Status checkbox
    val customDate: String = "" // Tanggal kegiatan yang diisi sendiri
)