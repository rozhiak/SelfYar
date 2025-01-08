package com.rmblack.selfyar.network.api

import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.network.models.request.BuyFoodRequest
import com.rmblack.selfyar.network.models.response.FoodOnBuy
import com.rmblack.selfyar.network.models.request.LoginRequest
import com.rmblack.selfyar.network.models.request.RegisterFcmRequest
import com.rmblack.selfyar.network.models.request.SellRequest
import com.rmblack.selfyar.network.models.response.LoginResponse
import com.rmblack.selfyar.network.models.response.OnSellFood
import com.rmblack.selfyar.network.models.response.ProfileResponse
import com.rmblack.selfyar.network.models.response.RegisterFcmResponse
import com.rmblack.selfyar.network.models.response.ReservedFood
import com.rmblack.selfyar.network.models.response.Self
import com.rmblack.selfyar.network.models.response.SellResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface FoodService {

    @POST("/api/v1/auth/login/")
    suspend fun login(
        @Body loginRequest: LoginRequest
    ): Response<LoginResponse>

    @GET("api/v1/samad/selfs/")
    suspend fun getSelfs(
        @Header("Authorization") accessToken: String
    ): Response<List<Self>>

    @GET("api/v1/samad/self/{selfID}/meals/")
    suspend fun getFoods(
        @Path("selfID") selfID: Int,
        @Header("Authorization") accessToken: String,
        @Query("date") date: String,
        @Query("mealType") mealType: Int
    ): Response<List<Food>>

    @GET("api/v1/buy/")
    suspend fun getFoodsOnBuy(
        @Header("Authorization") accessToken: String,
        @Query("date") date: String
    ): Response<List<FoodOnBuy>>

    @GET("api/v1/auth/profile/")
    suspend fun getProfile(
        @Header("Authorization") accessToken: String,
    ): Response<ProfileResponse>

    @POST("api/v1/buy/")
    suspend fun buyFood(
        @Header("Authorization") accessToken: String,
        @Body buyFoodRequest: BuyFoodRequest
    ): Response<FoodOnBuy>

    @POST("api/v1/sell/")
    suspend fun sellFood(
        @Header("Authorization") accessToken: String,
        @Body sellFoodRequest: SellRequest
    ): Response<SellResponse>

    @GET("api/v1/samad/reserved/")
    suspend fun getReservedFoods(
        @Header("Authorization") accessToken: String,
        @Query("date") date: String
    ): Response<List<ReservedFood>>

    @GET("api/v1/sell/")
    suspend fun getOnSellFoods(
        @Header("Authorization") accessToken: String,
        @Query("date") date: String
    ): Response<List<OnSellFood>>

    @DELETE("api/v1/sell/{id}/")
    suspend fun deleteSellItem(
        @Header("Authorization") accessToken: String,
        @Path("id") id: String
    ): Response<Any?>

    @DELETE("api/v1/buy/{id}/")
    suspend fun deleteBuyItem(
        @Header("Authorization") accessToken: String,
        @Path("id") id: String
    ): Response<Any?>

    @POST("api/v1/auth/devices/")
    suspend fun registerFcmToken(
        @Header("Authorization") accessToken: String,
        @Body registerFcmRequest: RegisterFcmRequest
    ): Response<RegisterFcmResponse?>

}