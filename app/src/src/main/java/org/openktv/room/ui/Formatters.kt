package org.openktv.room.ui

import java.text.NumberFormat
import java.util.Locale

fun formatDuration(seconds: Int): String {
    val safe = seconds.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return String.format(Locale.US, "%02d:%02d", mins, secs)
}

fun formatMmk(amount: Int): String {
    val formatted = NumberFormat.getIntegerInstance(Locale.US).format(amount)
    return "$formatted MMK"
}

fun formatPitch(semitones: Int): String = when {
    semitones > 0 -> "+$semitones"
    else -> semitones.toString()
}
