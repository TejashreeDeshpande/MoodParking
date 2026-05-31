package com.example.moodparking.mvi

sealed interface MoodEffect {
    data class ShowMessage(val message: String): MoodEffect
}