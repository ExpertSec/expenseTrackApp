// domain/usecase/DeleteTransactionUseCase.kt
package com.example.trackapp.domain.usecase

import com.example.trackapp.domain.model.Transaction
import com.example.trackapp.domain.repository.TransactionRepository
import javax.inject.Inject

class DeleteTransactionUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    suspend operator fun invoke(transaction: Transaction) =
        repository.deleteTransaction(transaction)
}