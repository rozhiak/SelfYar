package com.rmblack.selfyar.network.datasource

import com.rmblack.selfyar.network.api.FoodService
import com.rmblack.selfyar.network.models.request.BuyFoodRequest
import com.rmblack.selfyar.network.models.request.LoginRequest
import com.rmblack.selfyar.network.models.request.RegisterFcmRequest
import com.rmblack.selfyar.network.models.request.SellRequest
import javax.inject.Inject

class RemoteDataSource @Inject constructor(private val foodService: FoodService) {

    suspend fun login(loginRequest: LoginRequest) = foodService.login(loginRequest)

    suspend fun getSelfs(accessToken: String) = foodService.getSelfs(accessToken.appendBearer())

    suspend fun getFoods(
        selfID: Int, date: String, mealType: Int, accessToken: String
    ) = foodService.getFoods(
        selfID, accessToken.appendBearer(), date, mealType
    )

    suspend fun getFoodsOnBuy(accessToken: String, date: String) =
        foodService.getFoodsOnBuy(accessToken.appendBearer(), date)

    suspend fun getProfile(accessToken: String) = foodService.getProfile(accessToken.appendBearer())

    suspend fun buyFood(
        accessToken: String, buyRequest: BuyFoodRequest
    ) = foodService.buyFood(
        accessToken.appendBearer(), buyRequest
    )

    suspend fun sellFood(
        accessToken: String, sellRequest: SellRequest
    ) = foodService.sellFood(
        accessToken.appendBearer(), sellRequest
    )

    suspend fun getReservedFoods(
        accessToken: String, date: String
    ) = foodService.getReservedFoods(
        accessToken.appendBearer(), date
    )


    suspend fun getOnSellFoods(
        accessToken: String, date: String
    ) = foodService.getOnSellFoods(
        accessToken.appendBearer(), date
    )

    suspend fun deleteSellItem(
        accessToken: String, foodId: String
    ) = foodService.deleteSellItem(
        accessToken.appendBearer(), foodId
    )

    suspend fun deleteBuyItem(
        accessToken: String, foodId: String
    ) = foodService.deleteBuyItem(
        accessToken.appendBearer(), foodId
    )

    suspend fun registerFcmToken(
        accessToken: String, registerFcmRequest: RegisterFcmRequest
    ) = foodService.registerFcmToken(
        accessToken.appendBearer(), registerFcmRequest
    )

    private fun String.appendBearer() = "Bearer $this"

}