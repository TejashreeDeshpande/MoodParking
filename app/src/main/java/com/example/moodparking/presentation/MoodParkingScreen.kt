package com.example.moodparking.presentation

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.moodparking.mvi.MoodEffect
import com.example.moodparking.mvi.MoodIntent
import com.example.moodparking.presentation.components.MoodSelector
import com.example.moodparking.presentation.components.MoodSelectorLoading
import com.example.moodparking.presentation.components.SavedMoodCard

@Composable
fun MoodParkingScreen(
    viewModel: MoodViewModel
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.onIntent(MoodIntent.LoadMoods)
    }
    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is MoodEffect.ShowMessage -> {
                    snackbarHostState.showSnackbar(effect.message)
                }
            }
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState)
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                Text(
                    text = "Mood Parking",
                    style = MaterialTheme.typography.headlineLarge
                )

                Text(
                    text = "Park your mood. Observe your day.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item {
                if (state.isLoading) {
                    MoodSelectorLoading()
                } else {
                    MoodSelector(
                        selectedMood = state.selectedMood,
                        onMoodSelected = {
                            viewModel.onIntent(MoodIntent.SelectMood(it))
                        }
                    )
                }
            }

            item {
                OutlinedTextField(
                    value = state.note,
                    onValueChange = {
                        viewModel.onIntent(MoodIntent.UpdateNote(it))
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Add a short note") },
                    minLines = 3,
                    shape = RoundedCornerShape(16.dp)
                )
            }

            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(
                        onClick = {
                            viewModel.onIntent(MoodIntent.SaveMood)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Park Mood")
                    }

                    OutlinedButton(
                        onClick = {
                            viewModel.onIntent(MoodIntent.ClearToday)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Clear")
                    }
                }
            }

            item {
                Text(
                    text = "Mood History",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            items(state.savedMoods) { savedMood ->
                SavedMoodCard(savedMood)
            }
        }
    }
}

fun Modifier.shimmerEffect(): Modifier = composed {
    val transition = rememberInfiniteTransition()
    val translateAnim = transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1200,
                easing = LinearEasing
            )
        )
    )

    background(
        brush = Brush.linearGradient(
            colors = listOf(
                Color.DarkGray.copy(alpha = 0.6f),
                Color.Gray.copy(alpha = 0.3f),
                Color.DarkGray.copy(alpha = 0.6f)
            ),
            start = Offset.Zero,
            end = Offset(
                translateAnim.value,
                translateAnim.value
            )
        )
    )
}