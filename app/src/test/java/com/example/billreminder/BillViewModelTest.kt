package com.example.billreminder

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.billremider.ApiService
import com.example.billreminder.model.Bill
import com.example.billreminder.repository.BillRepository
import com.example.billreminder.ui.state.UiState
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class BillViewModelTest {

    private val fakeBills = listOf(
        Bill(1, "Electricity Bill", 100.0, "2024-12-25", false, "Monthly electricity bill"),
        Bill(2, "Water Bill", 50.0, "2024-12-20", true, "Monthly water bill"),
        Bill(3, "Internet Bill", 80.0, "2024-12-15", false, "Monthly internet subscription")
    )

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var viewModel: BillViewModel
    private lateinit var repository: BillRepository

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)

        val apiService = mockk<ApiService>()
        val context = mockk<android.content.Context>(relaxed = true)

        coEvery { apiService.getBills() } returns
                com.example.billremider.BinResponse(fakeBills)

        repository = BillRepository(apiService, context)
        viewModel = BillViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun refreshHomeScreen_setsBillsFromApi() = runTest {
        viewModel.refreshHomeScreen()
        advanceUntilIdle()

        val state = viewModel.state.value

        assertTrue(state.uiState is UiState.Success)
        assertEquals(3, state.bills.size)
        assertEquals(fakeBills.map { it.name }, state.bills.map { it.name })
    }

    @Test
    fun refreshHomeScreen_handlesApiError() = runTest {
        val apiService = mockk<ApiService>()
        val context = mockk<android.content.Context>(relaxed = true)

        coEvery { apiService.getBills() } throws RuntimeException("API Error")

        val errorViewModel = BillViewModel(BillRepository(apiService, context))

        errorViewModel.refreshHomeScreen()
        advanceUntilIdle()

        val state = errorViewModel.state.value

        assertTrue(state.uiState is UiState.Error)
        assertNotNull(state.error)
    }

    @Test
    fun selectBill_updatesSelectedBill() = runTest {
        val bill = fakeBills.first()

        viewModel.selectBill(bill)

        assertEquals(bill, viewModel.state.value.selectedBill)
    }
}
