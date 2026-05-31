package com.example.moodparking

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.moodparking.presentation.MoodParkingScreen
import com.example.moodparking.presentation.MoodViewModel
import com.example.moodparking.ui.theme.MoodParkingTheme
import androidx.lifecycle.viewmodel.compose.viewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MoodParkingTheme {
                val viewModel: MoodViewModel = viewModel()
                MoodParkingScreen(viewModel)
            }
        }
    }
}