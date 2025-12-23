package com.example.billreminder.ui.action

import com.example.billreminder.model.Bill
import com.example.billreminder.model.TransactionEntity

sealed class BillAction {
    data object FetchBills : BillAction()
    data class FetchBillsSuccess(val bills: List<Bill>) : BillAction()
    data class FetchBillsError(val error: String) : BillAction()

    data class UpdateSelectedBill(val bill: Bill?) : BillAction()

    data object FetchHistory : BillAction()
    data class FetchHistorySuccess(val transactions: List<TransactionEntity>) : BillAction()
    data class FetchHistoryError(val error: String) : BillAction()
}
