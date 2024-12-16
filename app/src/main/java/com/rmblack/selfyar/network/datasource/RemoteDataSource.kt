package com.rmblack.selfyar.network.datasource

import com.rmblack.selfyar.network.api.FoodService
import com.rmblack.selfyar.network.models.request.LoginRequest
import javax.inject.Inject

class RemoteDataSource @Inject constructor(private val foodService: FoodService) {

    suspend fun login(loginRequest: LoginRequest) = foodService.login(loginRequest)

    suspend fun getSelfs(accessToken: String) = foodService.getSelfs(accessToken.appendBearer())

    suspend fun getFoods(
        selfID: Int,
        date: String,
        mealType: Int,
        accessToken: String
    ) = foodService.getFoods(
        selfID,
        "Bearer $accessToken",
        date,
        mealType
    )

    suspend fun getFoodsOnBuy(accessToken: String) = foodService.getFoodsOnBuy(accessToken.appendBearer())

    suspend fun getProfile(accessToken: String) = foodService.getProfile(accessToken.appendBearer())

    private fun String.appendBearer() = "Bearer $this"

}