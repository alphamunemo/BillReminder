package com.example.billreminder.mvl

import com.example.billreminder.model.Bill
import com.example.billreminder.ui.action.BillAction
import com.example.billreminder.ui.state.BillState
import com.example.billreminder.ui.state.UiState
import org.junit.Assert.*
import org.junit.Test

class BillReducerTest {

    private val fakeBills = listOf(
        Bill(1, "Rent", 1200.0, "2024-12-01", false, "Monthly rent"),
        Bill(2, "Phone", 75.0, "2024-12-05", true, "Phone bill")
    )

    @Test
    fun `FetchBills sets uiState to Loading`() {
        val oldState = BillState(uiState = UiState.Success)

        val newState = billReducer(oldState, BillAction.FetchBills)

        assertTrue(newState.uiState is UiState.Loading)
        assertNull(newState.error)
    }

    @Test
    fun `FetchBillsSuccess sets bills and Success state`() {
        val newState = billReducer(
            BillState(),
            BillAction.FetchBillsSuccess(fakeBills)
        )

        assertTrue(newState.uiState is UiState.Success)
        assertEquals(2, newState.bills.size)
        assertEquals("Rent", newState.bills.first().name)
    }

    @Test
    fun `FetchBillsError sets Error state`() {
        val newState = billReducer(
            BillState(),
            BillAction.FetchBillsError("Network error")
        )

        assertTrue(newState.uiState is UiState.Error)
        assertNotNull(newState.error)
        assertEquals("Network error", newState.error?.message)
    }

    @Test
    fun `UpdateSelectedBill updates selected bill`() {
        val bill = fakeBills.first()

        val newState = billReducer(
            BillState(),
            BillAction.UpdateSelectedBill(bill)
        )

        assertEquals(bill, newState.selectedBill)
    }

    @Test
    fun `UpdateSelectedBill clears selected bill when null`() {
        val oldState = BillState(selectedBill = fakeBills.first())

        val newState = billReducer(
            oldState,
            BillAction.UpdateSelectedBill(null)
        )

        assertNull(newState.selectedBill)
    }
}
