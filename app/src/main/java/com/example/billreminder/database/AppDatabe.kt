package com.example.billreminder.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.billreminder.dao.BillDao
import com.example.billreminder.model.Bill
import com.example.billreminder.model.TransactionEntity

@Database(entities = [Bill::class, TransactionEntity::class], version = 2)
abstract class AppDatabase : RoomDatabase() {
    abstract fun billDao(): BillDao
}
