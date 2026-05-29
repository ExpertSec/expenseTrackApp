// domain/model/Transaction.kt
package com.example.trackapp.domain.model

import java.time.LocalDate

data class Transaction(
    val id: Long = 0,
    val title: String,
    val amount: Double,
    val category: Category,
    val type: TransactionType,
    val date: LocalDate,
    val note: String = ""
)

enum class TransactionType {
    INCOME, EXPENSE
}

enum class Category(val label: String, val emoji: String) {
    FOOD("Makanan", "🍔"),
    TRANSPORT("Transportasi", "🚗"),
    SHOPPING("Belanja", "🛍️"),
    HEALTH("Kesehatan", "💊"),
    ENTERTAINMENT("Hiburan", "🎬"),
    EDUCATION("Pendidikan", "📚"),
    BILLS("Tagihan", "🧾"),
    SALARY("Gaji", "💼"),
    OTHER("Lainnya", "📦")
}