package com.example.billreminder.repository

import android.content.Context
import com.example.billreminder.model.Bill
import com.example.billreminder.network.ApiService
import com.example.billreminder.network.BinResponse
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class BillRepositoryTest {

    private val fakeBills = listOf(
        Bill(1, "Gas", 60.0, "2024-12-10", false, "Gas bill"),
        Bill(2, "Water", 40.0, "2024-12-15", true, "Water bill")
    )

    @Test
    fun `getBills returns bills from ApiService`() = runTest {
        val apiService = mockk<ApiService>()
        val context = mockk<Context>(relaxed = true)

        coEvery { apiService.getBills() } returns BinResponse(fakeBills)

        val repository = BillRepository(apiService, context)

        val result = repository.getBills()

        assertEquals(2, result.size)
        assertEquals("Gas", result[0].name)
    }

    @Test
    fun `getBillById returns correct bill`() = runTest {
        val apiService = mockk<ApiService>()
        val context = mockk<Context>(relaxed = true)

        coEvery { apiService.getBills() } returns BinResponse(fakeBills)

        val repository = BillRepository(apiService, context)

        val bill = repository.getBillById(2)

        assertEquals("Water", bill?.name)
    }
}
