package com.example.billreminder.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "bills")
data class Bill(
    @PrimaryKey
    @SerializedName("id")
    val id: Int,

    @SerializedName("name")
    val name: String,

    @SerializedName("amount")
    val amount: Double,

    // IMPORTANT: yyyy-MM-dd (example 2026-01-15)
    @SerializedName("dueDate")
    val dueDate: String,

    @SerializedName("isPaid")
    val isPaid: Boolean,

    @SerializedName("description")
    val description: String,

    // NEW: auto-pay flag (default false so JSON still works)
    @SerializedName("isAutoPay")
    val isAutoPay: Boolean = false
)
