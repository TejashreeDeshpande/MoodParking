package com.example.moodparking.mvi

import com.example.moodparking.model.Mood

data class MoodState(
    val isLoading: Boolean = true,
    val moods: List<Mood> = emptyList(),
    val selectedMood: Mood? = null,
    val note: String = "",
    val savedMoods: List<SavedMood> = emptyList()
)

data class SavedMood(
    val mood: Mood,
    val note: String,
    val timestamp: Long
)