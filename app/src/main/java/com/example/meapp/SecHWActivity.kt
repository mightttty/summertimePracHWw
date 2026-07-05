package com.example.meapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*

class SecondHomeWorkActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                var currentScreen by remember { mutableStateOf(1) }

                if (currentScreen == 1) {
                    FirstScreen(onNavigateToSecond = { currentScreen = 2 })
                } else {
                    SecondScreen(onBack = { currentScreen = 1 })
                }
            }
        }
    }
}