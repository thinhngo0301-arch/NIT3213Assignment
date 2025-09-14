package com.example.nit3213assignment.home.network

import com.example.nit3213assignment.home.data.AuthResponse
import com.example.nit3213assignment.home.data.DashboardResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @POST("footscray/auth")
    suspend fun login(
        @Body body: Map<String, Int>
    ): AuthResponse

    @GET("dashboard/{keypass}")
    suspend fun getDashboard(
        @Path("keypass") keypass: String
    ): DashboardResponse
}
