package com.example.moodparking.mvi

import com.example.moodparking.model.Mood

sealed interface MoodIntent {
    data object LoadMoods : MoodIntent
    data class SelectMood(val mood: Mood) : MoodIntent
    data class UpdateNote(val note: String) : MoodIntent
    data object SaveMood : MoodIntent
    data object ClearToday : MoodIntent
}