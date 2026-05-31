package com.example.moodparking.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.moodparking.presentation.shimmerEffect

@Composable
fun MoodShimmerItem() {
    Box(
        modifier = Modifier
            .width(100.dp)
            .height(72.dp)
            .clip(RoundedCornerShape(16.dp))
            .shimmerEffect()
    )
}