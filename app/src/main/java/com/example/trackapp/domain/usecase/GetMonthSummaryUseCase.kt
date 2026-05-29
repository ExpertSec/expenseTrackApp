// domain/usecase/GetMonthSummaryUseCase.kt
package com.example.trackapp.domain.usecase

import com.example.trackapp.domain.model.MonthSummary
import com.example.trackapp.domain.model.TransactionType
import com.example.trackapp.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

class GetMonthSummaryUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    operator fun invoke(month: Int, year: Int): Flow<MonthSummary> {
        val incomeFlow = repository.getTotalByTypeAndMonth(TransactionType.INCOME, month, year)
        val expenseFlow = repository.getTotalByTypeAndMonth(TransactionType.EXPENSE, month, year)
        return combine(incomeFlow, expenseFlow) { income, expense ->
            MonthSummary(
                month = month,
                year = year,
                totalIncome = income ?: 0.0,
                totalExpense = expense ?: 0.0
            )
        }
    }
}