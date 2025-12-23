package com.example.billreminder.notifications

import android.content.Context
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.example.billreminder.model.Bill
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.concurrent.TimeUnit

object ReminderScheduler {

    // We keep it simple: user enters yyyy-MM-dd (example 2026-01-15)
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    fun scheduleForBill(context: Context, bill: Bill) {
        val dueMillis = parseDueMillis(bill.dueDate) ?: return

        // 1 day before due date
        scheduleOne(
            context = context,
            uniqueName = NotificationConstants.dueWorkName(bill.id),
            bill = bill,
            triggerAtMillis = dueMillis - TimeUnit.DAYS.toMillis(1),
            message = "Due tomorrow"
        )

        // 5 days before auto-pay deduction
        if (bill.isAutoPay) {
            scheduleOne(
                context = context,
                uniqueName = NotificationConstants.autopayWorkName(bill.id),
                bill = bill,
                triggerAtMillis = dueMillis - TimeUnit.DAYS.toMillis(5),
                message = "Auto-pay will deduct in 5 days"
            )
        } else {
            cancel(context, NotificationConstants.autopayWorkName(bill.id))
        }
    }

    fun cancelAllForBill(context: Context, billId: Int) {
        cancel(context, NotificationConstants.dueWorkName(billId))
        cancel(context, NotificationConstants.autopayWorkName(billId))
    }

    private fun cancel(context: Context, uniqueName: String) {
        WorkManager.getInstance(context).cancelUniqueWork(uniqueName)
    }

    private fun scheduleOne(
        context: Context,
        uniqueName: String,
        bill: Bill,
        triggerAtMillis: Long,
        message: String
    ) {
        val delayMillis = triggerAtMillis - System.currentTimeMillis()
        if (delayMillis <= 0L) return // skip past times

        val request = OneTimeWorkRequestBuilder<BillReminderWorker>()
            .setInitialDelay(delayMillis, TimeUnit.MILLISECONDS)
            .setInputData(
                workDataOf(
                    NotificationConstants.KEY_BILL_ID to bill.id,
                    NotificationConstants.KEY_BILL_NAME to bill.name,
                    NotificationConstants.KEY_MESSAGE to message
                )
            )
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            uniqueName,
            ExistingWorkPolicy.REPLACE,
            request
        )
    }

    private fun parseDueMillis(dueDate: String): Long? {
        return try { dateFormat.parse(dueDate)?.time } catch (_: Exception) { null }
    }
}

