package com.rmblack.selfyar.network.api

import com.rmblack.selfyar.network.models.request.LoginRequest
import com.rmblack.selfyar.network.models.response.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface FoodService {

    @POST("/api/v1/auth/login/")
    suspend fun login(
        @Body loginRequest: LoginRequest
    ): Response<LoginResponse>

}