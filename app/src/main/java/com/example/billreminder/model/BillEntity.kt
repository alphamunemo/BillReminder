package com.example.billreminder.model

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "bills")
data class BillEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val amount: Double,
    val dueDate: String,
    val isPaid: Boolean,
    val description: String
    )