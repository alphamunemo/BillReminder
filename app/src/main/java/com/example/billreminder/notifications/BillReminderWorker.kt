package com.example.billreminder.notifications

import android.Manifest
import android.content.Context
import androidx.annotation.RequiresPermission
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class BillReminderWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    override suspend fun doWork(): Result {
        val billName = inputData.getString(NotificationConstants.KEY_BILL_NAME) ?: "Bill"
        val message = inputData.getString(NotificationConstants.KEY_MESSAGE) ?: "Reminder"

        NotificationUtils.show(
            context = applicationContext,
            title = "BillReminder",
            message = "$billName: $message"
        )
        return Result.success()
    }
}

