package com.example.billreminder.repository

import android.content.Context
import androidx.room.Room
import com.example.billreminder.database.AppDatabase
import com.example.billreminder.model.Bill
import com.example.billreminder.model.TransactionEntity
import com.example.billreminder.network.ApiService
import com.example.billreminder.notifications.ReminderScheduler

class BillRepository(
    private val api: ApiService,
    private val context: Context
) {
    private val db = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "my-database"
    )
        .fallbackToDestructiveMigration()
        .build()

    private val billDao = db.billDao()

    // Room-first + JSONBin sync
    suspend fun getBills(): List<Bill> {
        val local = billDao.getAll()
        val finalList = try {
            val remote = api.getBills().record
            billDao.insertAll(remote)
            billDao.getAll()
        } catch (_: Exception) {
            local
        }

        // schedule notifications for what we have
        finalList.forEach { ReminderScheduler.scheduleForBill(context, it) }
        return finalList
    }

    suspend fun getBillById(id: Int): Bill? {
        return billDao.getBillById(id)
    }

    suspend fun upsertBill(bill: Bill): Bill {
        val toSave = if (bill.id == 0) {
            val nextId = (billDao.getAll().maxOfOrNull { it.id } ?: 0) + 1
            bill.copy(id = nextId)
        } else bill

        billDao.insert(toSave)
        ReminderScheduler.scheduleForBill(context, toSave)
        return toSave
    }

    suspend fun deleteBill(bill: Bill) {
        billDao.delete(bill)
        ReminderScheduler.cancelAllForBill(context, bill.id)
    }

    // Transactions (history)
    suspend fun markPaidManual(billId: Int) {
        val bill = billDao.getBillById(billId) ?: return
        billDao.insert(
            bill.copy(isPaid = true)
        )
        billDao.insertTransaction(
            TransactionEntity(
                billId = bill.id,
                nameSnapshot = bill.name,
                amount = bill.amount,
                occurredAtMillis = System.currentTimeMillis(),
                type = "MANUAL"
            )
        )
    }

    suspend fun recordAutoPayment(billId: Int) {
        val bill = billDao.getBillById(billId) ?: return
        billDao.insert(
            bill.copy(isPaid = true)
        )
        billDao.insertTransaction(
            TransactionEntity(
                billId = bill.id,
                nameSnapshot = bill.name,
                amount = bill.amount,
                occurredAtMillis = System.currentTimeMillis(),
                type = "AUTO"
            )
        )
    }

    suspend fun getTransactions(): List<TransactionEntity> = billDao.getTransactions()
}
