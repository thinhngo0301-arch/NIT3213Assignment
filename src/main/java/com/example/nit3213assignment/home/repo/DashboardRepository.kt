package com.example.nit3213assignment.home.repo

import com.example.nit3213assignment.home.data.AuthResponse
import com.example.nit3213assignment.home.data.DashboardResponse
import com.example.nit3213assignment.home.network.ApiService
import jakarta.inject.Inject


class DashboardRepository @Inject constructor(
    private val api: ApiService
) {
    suspend fun login(first: String, id: String): AuthResponse =
        api.login(mapOf("username" to first, "password" to id))

    suspend fun dashboard(keypass: String): DashboardResponse =
        api.getDashboard(keypass)
}
