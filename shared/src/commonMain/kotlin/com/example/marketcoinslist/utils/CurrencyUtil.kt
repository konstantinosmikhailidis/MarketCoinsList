package com.example.marketcoinslist.utils

fun String.toCurrencySymbol(): String {
    return when (this.lowercase()) {
        "eur" -> "€"
        "rub" -> "₽"
        "gbp" -> "£"
        "jpy" -> "¥"
        else -> "$"
    }
}