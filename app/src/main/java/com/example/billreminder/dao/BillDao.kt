package com.example.billreminder.dao

import androidx.room.*
import com.example.billreminder.model.Bill
import com.example.billreminder.model.TransactionEntity

@Dao
interface BillDao {

    // Bills
    @Query("SELECT * FROM bills")
    suspend fun getAll(): List<Bill>

    @Query("SELECT * FROM bills WHERE id = :id")
    suspend fun getBillById(id: Int): Bill?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(bills: List<Bill>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(bill: Bill)

    @Delete
    suspend fun delete(bill: Bill)

    // Transactions
    @Insert
    suspend fun insertTransaction(tx: TransactionEntity)

    @Query("SELECT * FROM transactions ORDER BY occurredAtMillis DESC")
    suspend fun getTransactions(): List<TransactionEntity>
}
