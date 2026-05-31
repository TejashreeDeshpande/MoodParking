package com.example.moodparking.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moodparking.model.Mood
import com.example.moodparking.mvi.MoodEffect
import com.example.moodparking.mvi.MoodIntent
import com.example.moodparking.mvi.MoodState
import com.example.moodparking.mvi.SavedMood
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MoodViewModel : ViewModel() {
    private val _state = MutableStateFlow(MoodState())
    val state: StateFlow<MoodState> = _state

    private val _effect = Channel<MoodEffect>()
    val effect = _effect.receiveAsFlow()

    fun onIntent(intent: MoodIntent) {
        when (intent) {
            MoodIntent.LoadMoods -> loadMoods()
            is MoodIntent.SelectMood -> {
                _state.update {
                    it.copy(selectedMood = intent.mood)
                }
            }

            is MoodIntent.UpdateNote -> {
                _state.update {
                    it.copy(note = intent.note)
                }
            }

            MoodIntent.SaveMood -> saveMood()

            MoodIntent.ClearToday -> clearToday()
        }
    }

    private fun loadMoods() {
        viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true)
            }
            delay(2000)

            _state.update {
                it.copy(
                    isLoading = false,
                    moods = Mood.entries
                )
            }
        }
    }
    private fun saveMood() {
        val currentState = _state.value
        val mood = currentState.selectedMood

        if (mood == null) {
            sendEffect("Select a mood first")
            return
        }

        val savedMood = SavedMood(
            mood = mood,
            note = currentState.note.ifBlank { "No note added" },
            timestamp = System.currentTimeMillis()
        )

        _state.update {
            it.copy(
                savedMoods = listOf(savedMood) + it.savedMoods,
                selectedMood = null,
                note = ""
            )
        }

        sendEffect("${mood.label} mood parked!")
    }

    private fun clearToday() {
        _state.update {
            it.copy(
                selectedMood = null,
                note = ""
            )
        }

        sendEffect("Today’s mood cleared")
    }

    private fun sendEffect(message: String) {
        _effect.trySend(MoodEffect.ShowMessage(message))
    }
}