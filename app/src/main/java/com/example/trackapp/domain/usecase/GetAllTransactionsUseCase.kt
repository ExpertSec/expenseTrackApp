// domain/usecase/GetAllTransactionsUseCase.kt
package com.example.trackapp.domain.usecase

import com.example.trackapp.domain.model.Transaction
import com.example.trackapp.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllTransactionsUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    operator fun invoke(): Flow<List<Transaction>> = repository.getAllTransactions()
}