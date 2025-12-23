package com.example.billreminder.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val billId: Int,
    val nameSnapshot: String,
    val amount: Double,
    val occurredAtMillis: Long,
    val type: String // "MANUAL" or "AUTO"
)
