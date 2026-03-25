package com.example.createrealtime

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.createrealtime.ui.theme.CreaterealtimeTheme
import androidx.compose.foundation.layout.padding

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CreaterealtimeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { paddingValues ->
                    HomeScreen(
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }
        }
    }
}