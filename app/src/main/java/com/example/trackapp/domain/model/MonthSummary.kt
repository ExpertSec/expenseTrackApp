// domain/model/MonthSummary.kt
package com.example.trackapp.domain.model

data class MonthSummary(
    val month: Int,
    val year: Int,
    val totalIncome: Double,
    val totalExpense: Double,
    val balance: Double = totalIncome - totalExpense
)

data class CategorySummary(
    val category: Category,
    val total: Double,
    val percentage: Float
)