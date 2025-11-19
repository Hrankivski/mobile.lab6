package com.example.lab6.logic

object Validation {
    fun toDoubleOrZero(value: String): Double =
        value.replace(',', '.').toDoubleOrNull() ?: 0.0

    fun toIntOrZero(value: String): Int =
        value.trim().toIntOrNull() ?: 0
}
