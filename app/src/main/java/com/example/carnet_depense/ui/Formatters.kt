package com.example.carnet_depense.ui

import com.example.carnet_depense.data.TransactionType
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlin.math.abs

private const val NBSP = "\u00A0"
fun groupDigits(digits: String): String = digits.reversed().chunked(3).joinToString(NBSP).reversed()
fun formatAr(value: Long): String {
    val sign = if (value < 0) "−" else ""
    return "$sign${groupDigits(abs(value).toString())}${NBSP}Ar"
}

fun formatSignedAmount(amount: Long, type: TransactionType): String {
    val sign = if (type == TransactionType.INCOME) "+" else "−"
    return "$sign$NBSP${groupDigits(amount.toString())}${NBSP}Ar"
}

fun formatTransactionDate(timestamp: Long, now: Long = System.currentTimeMillis()): String {
    val locale = Locale.FRANCE
    val time = SimpleDateFormat("HH:mm", locale).format(Date(timestamp))
    val date = Calendar.getInstance().apply {
        timeInMillis = timestamp
    }
    val today = Calendar.getInstance().apply {
        timeInMillis = now
    }
    val yesterday = Calendar.getInstance().apply {
        timeInMillis = now
        add(Calendar.DAY_OF_YEAR, -1)
    }

    fun sameDay(a: Calendar, b: Calendar) =
        a.get(Calendar.YEAR) == b.get(Calendar.YEAR) && a.get(Calendar.DAY_OF_YEAR) == b.get(Calendar.DAY_OF_YEAR)

    return when {
        sameDay(date, today) -> "Aujourd'hui · $time"
        sameDay(date, yesterday) -> "Hier · $time"
        date.get(Calendar.YEAR) == today.get(Calendar.YEAR) ->
            "${SimpleDateFormat("d MMM", locale).format(Date(timestamp))} · $time"
        else ->
            "${SimpleDateFormat("d MMM yyyy", locale).format(Date(timestamp))} · $time"
    }
}