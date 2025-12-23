package com.example.billreminder.notifications

object NotificationConstants {
    const val CHANNEL_ID = "bill_reminders"
    const val CHANNEL_NAME = "Bill Reminders"

    const val KEY_BILL_ID = "bill_id"
    const val KEY_BILL_NAME = "bill_name"
    const val KEY_MESSAGE = "message"

    fun dueWorkName(billId: Int) = "bill_due_$billId"
    fun autopayWorkName(billId: Int) = "bill_autopay_$billId"
}

