package com.example.billreminder.network

import com.example.billreminder.model.Bill
import retrofit2.http.GET
import retrofit2.http.Headers

interface ApiService {
    @GET("6912d597d0ea881f40e11e15/latest")
    @Headers("X-Master-Key: \$2a\$10\$kU7ZJ58HHTFTnxfWrgz82e7XoX7r17sfeBBELBXzP/35j0o5Kf8CC")
    suspend fun getBills(): BinResponse
}

data class BinResponse(
    val record: List<Bill>
)
