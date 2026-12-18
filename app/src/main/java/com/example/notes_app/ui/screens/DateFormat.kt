package com.example.notes_app.ui.screens

import android.text.format.DateUtils
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatShortDate(time: Long): String {
    val pattern = if (DateUtils.isToday(time)) "h:mm a" else "dd/MM/yy"
    return SimpleDateFormat(pattern, Locale.getDefault()).format(Date(time))
}

fun formatFullDate(time: Long): String {
    return SimpleDateFormat("d MMMM yyyy 'at' h:mm a", Locale.getDefault()).format(Date(time))
}
