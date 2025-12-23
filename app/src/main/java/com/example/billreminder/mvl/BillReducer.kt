package com.example.billreminder.mvl

import com.example.billreminder.ui.action.BillAction
import com.example.billreminder.ui.state.BillState
import com.example.billreminder.ui.state.UiState

fun billReducer(oldState: BillState, action: BillAction): BillState {
    return when (action) {
        is BillAction.FetchBills -> oldState.copy(uiState = UiState.Loading, error = null)

        is BillAction.FetchBillsSuccess -> oldState.copy(
            uiState = UiState.Success,
            bills = action.bills,
            error = null
        )

        is BillAction.FetchBillsError -> oldState.copy(
            uiState = UiState.Error,
            error = Exception(action.error)
        )

        is BillAction.UpdateSelectedBill -> oldState.copy(selectedBill = action.bill)

        is BillAction.FetchHistory -> oldState // no UI change needed

        is BillAction.FetchHistorySuccess -> oldState.copy(
            transactions = action.transactions
        )

        is BillAction.FetchHistoryError -> oldState.copy(
            error = Exception(action.error)
        )
    }
}
