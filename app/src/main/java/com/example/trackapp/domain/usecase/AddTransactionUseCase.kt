// domain/usecase/AddTransactionUseCase.kt
package com.example.trackapp.domain.usecase

import com.example.trackapp.domain.model.Transaction
import com.example.trackapp.domain.repository.TransactionRepository
import javax.inject.Inject

class AddTransactionUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    suspend operator fun invoke(transaction: Transaction): Result<Long> {
        if (transaction.title.isBlank())
            return Result.failure(Exception("Judul tidak boleh kosong"))
        if (transaction.amount <= 0)
            return Result.failure(Exception("Nominal harus lebih dari 0"))
        return Result.success(repository.insertTransaction(transaction))
    }
}