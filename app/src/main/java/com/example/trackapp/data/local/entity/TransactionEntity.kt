// data/local/entity/TransactionEntity.kt
package com.example.trackapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.trackapp.domain.model.Category
import com.example.trackapp.domain.model.Transaction
import com.example.trackapp.domain.model.TransactionType
import java.time.LocalDate

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val amount: Double,
    val category: String,
    val type: String,
    val date: String, // ISO format: yyyy-MM-dd
    val note: String = ""
)

fun TransactionEntity.toDomain(): Transaction = Transaction(
    id = id,
    title = title,
    amount = amount,
    category = Category.valueOf(category),
    type = TransactionType.valueOf(type),
    date = LocalDate.parse(date),
    note = note
)

fun Transaction.toEntity(): TransactionEntity = TransactionEntity(
    id = id,
    title = title,
    amount = amount,
    category = category.name,
    type = type.name,
    date = date.toString(),
    note = note
)