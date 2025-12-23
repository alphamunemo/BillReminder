package com.example.billreminder

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.billreminder.model.Bill
import com.example.billreminder.mvl.billReducer
import com.example.billreminder.repository.BillRepository
import com.example.billreminder.ui.action.BillAction
import com.example.billreminder.ui.state.BillState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BillViewModel(private val repository: BillRepository) : ViewModel() {

    private val _state = MutableStateFlow(BillState())
    val state: StateFlow<BillState> = _state.asStateFlow()

    private fun fireAction(action: BillAction) {
        _state.value = billReducer(_state.value, action)
    }

    fun selectBill(bill: Bill) {
        fireAction(BillAction.UpdateSelectedBill(bill))
    }

    fun clearSelectedBill() {
        fireAction(BillAction.UpdateSelectedBill(null))
    }

    init {
        refreshHomeScreen()
    }

    fun refreshHomeScreen() {
        fireAction(BillAction.FetchBills)
        viewModelScope.launch {
            try {
                val bills = repository.getBills()
                fireAction(BillAction.FetchBillsSuccess(bills))
            } catch (e: Exception) {
                fireAction(BillAction.FetchBillsError(e.message ?: "Unknown error"))
            }
        }
    }

    fun refreshDetailsScreen() {
        viewModelScope.launch {
            try {
                val billId = state.value.selectedBill?.id ?: return@launch
                val updated = repository.getBillById(billId)
                fireAction(BillAction.UpdateSelectedBill(updated))
            } catch (e: Exception) {
                Log.e("ViewModel", "Error loading bill details: ${e.message}", e)
            }
        }
    }

    fun saveBill(bill: Bill) {
        viewModelScope.launch {
            try {
                val saved = repository.upsertBill(bill)
                fireAction(BillAction.UpdateSelectedBill(saved))
                refreshHomeScreen()
            } catch (e: Exception) {
                Log.e("ViewModel", "Error saving bill: ${e.message}", e)
            }
        }
    }

    fun deleteSelectedBill() {
        val bill = state.value.selectedBill ?: return
        viewModelScope.launch {
            try {
                repository.deleteBill(bill)
                clearSelectedBill()
                refreshHomeScreen()
            } catch (e: Exception) {
                Log.e("ViewModel", "Error deleting bill: ${e.message}", e)
            }
        }
    }

    fun markSelectedPaidManual() {
        val billId = state.value.selectedBill?.id ?: return
        viewModelScope.launch {
            repository.markPaidManual(billId)
            refreshDetailsScreen()
            refreshHomeScreen()
        }
    }

    fun loadHistory() {
        fireAction(BillAction.FetchHistory)
        viewModelScope.launch {
            try {
                val tx = repository.getTransactions()
                fireAction(BillAction.FetchHistorySuccess(tx))
            } catch (e: Exception) {
                fireAction(BillAction.FetchHistoryError(e.message ?: "Failed to load history"))
            }
        }
    }
}

class BillViewModelFactory(private val repository: BillRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BillViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BillViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
