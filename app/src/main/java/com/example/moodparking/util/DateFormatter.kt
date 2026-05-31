package com.example.moodparking.util

import android.annotation.SuppressLint
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateFormatter {

    @SuppressLint("ConstantLocale")
    private val formatter = SimpleDateFormat(
        "MMM dd, hh:mm a",
        Locale.getDefault()
    )

    fun format(timestamp: Long): String {
        return formatter.format(Date(timestamp))
    }
}