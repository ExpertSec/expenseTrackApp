// domain/usecase/GetTransactionsByMonthUseCase.kt
package com.example.trackapp.domain.usecase

import com.example.trackapp.domain.model.Transaction
import com.example.trackapp.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTransactionsByMonthUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    operator fun invoke(month: Int, year: Int): Flow<List<Transaction>> =
        repository.getTransactionsByMonth(month, year)
}