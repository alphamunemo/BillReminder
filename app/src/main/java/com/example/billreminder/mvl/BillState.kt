package com.example.billreminder.ui.state

import com.example.billreminder.model.Bill
import com.example.billreminder.model.TransactionEntity

sealed class UiState {
    object Loading : UiState()
    object Success : UiState()
    object Error : UiState()
    object Empty : UiState()
}

data class BillState(
    val uiState: UiState = UiState.Loading,
    val selectedBill: Bill? = null,
    val bills: List<Bill> = emptyList(),
    val transactions: List<TransactionEntity> = emptyList(),
    val error: Exception? = null
)
