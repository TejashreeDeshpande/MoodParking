package com.example.moodparking.model

import androidx.compose.ui.graphics.Color

enum class Mood(
    val emoji: String,
    val label: String,
    val color: Color
) {
    Focused("🎯", "Focused", Color(0xFF3B82F6)),
    Productive("🚀", "Productive", Color(0xFF2563EB)),
    Calm("🌿", "Calm", Color(0xFF10B981)),
    Happy("⚡", "Happy", Color(0xFFEC4899)),
    Curious("🤔", "Curious", Color(0xFF06B6D4)),
    Learning("📚", "Learning", Color(0xFF0EA5E9)),
    Stuck("🧩", "Stuck", Color(0xFFF59E0B)),
    Tired("☕", "Tired", Color(0xFF8B5CF6))
}