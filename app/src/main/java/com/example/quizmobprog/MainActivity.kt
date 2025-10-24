package com.example.quizmobprog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.quizmobprog.ui.screens.TaskListScreen // <-- Import layar Anda
import com.example.quizmobprog.ui.theme.QuizMobProgTheme // <-- Ganti ini dengan nama Tema Anda

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Gunakan tema dari folder theme/
            QuizMobProgTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Panggil layar utama Anda di sini
                    TaskListScreen()
                }
            }
        }
    }
}