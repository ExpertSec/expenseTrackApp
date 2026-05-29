// domain/usecase/GetCategorySummaryUseCase.kt
package com.example.trackapp.domain.usecase

import com.example.trackapp.domain.model.CategorySummary
import com.example.trackapp.domain.model.TransactionType
import com.example.trackapp.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetCategorySummaryUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    operator fun invoke(month: Int, year: Int): Flow<List<CategorySummary>> =
        repository.getTransactionsByMonth(month, year).map { transactions ->
            val expenses = transactions.filter { it.type == TransactionType.EXPENSE }
            val totalExpense = expenses.sumOf { it.amount }
            if (totalExpense == 0.0) return@map emptyList()

            expenses
                .groupBy { it.category }
                .map { (category, txList) ->
                    val total = txList.sumOf { it.amount }
                    CategorySummary(
                        category = category,
                        total = total,
                        percentage = ((total / totalExpense) * 100).toFloat()
                    )
                }
                .sortedByDescending { it.total }
        }
}