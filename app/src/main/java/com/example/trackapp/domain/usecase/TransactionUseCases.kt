// domain/usecase/TransactionUseCases.kt
package com.example.trackapp.domain.usecase

data class TransactionUseCases(
    val getAllTransactions: GetAllTransactionsUseCase,
    val getTransactionsByMonth: GetTransactionsByMonthUseCase,
    val searchTransactions: SearchTransactionsUseCase,
    val getTransactionById: GetTransactionByIdUseCase,
    val addTransaction: AddTransactionUseCase,
    val updateTransaction: UpdateTransactionUseCase,
    val deleteTransaction: DeleteTransactionUseCase,
    val getMonthSummary: GetMonthSummaryUseCase,
    val getCategorySummary: GetCategorySummaryUseCase
)