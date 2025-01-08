package com.rmblack.selfyar.repository

import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.network.models.response.FoodOnBuy
import com.rmblack.selfyar.network.api.BaseApiResponse
import com.rmblack.selfyar.network.datasource.RemoteDataSource
import com.rmblack.selfyar.network.models.ApiCallResult
import com.rmblack.selfyar.network.models.request.BuyFoodRequest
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
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import saman.zamani.persiandate.PersianDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class Repository @Inject constructor(
    private val remoteDataSource: RemoteDataSource
) : BaseApiResponse() {

    fun login(
        studentID: String,
        password: String
    ): Flow<ApiCallResult<LoginResponse>> {
        return flow {
            emit(
                safeApiCall {
                    remoteDataSource.login(
                        LoginRequest(
                            studentID,
                            password
                        )
                    )
                }
            )
        }.flowOn(Dispatchers.IO)
    }

    fun getSelfs(
        accessToken: String
    ): Flow<ApiCallResult<List<Self>>> {
        return flow {
            emit(
                safeApiCall {
                    remoteDataSource.getSelfs(
                        accessToken
                    )
                }
            )
        }
    }

    fun getFoods(
        selfID: Int,
        date: PersianDate,
        mealType: Int,
        accessToken: String
    ): Flow<ApiCallResult<List<Food>>> {
        return flow {
            emit(
                safeApiCall {
                    val dateForServer = "${date.grgYear}-${date.grgMonth}-${date.grgDay}"
                    remoteDataSource.getFoods(
                        selfID,
                        dateForServer,
                        mealType,
                        accessToken
                    )
                }
            )
        }
    }

    fun getFoodsOnBuy(
        accessToken: String,
        date: PersianDate
    ): Flow<ApiCallResult<List<FoodOnBuy>>> {
        return flow {
            emit(
                safeApiCall {
                    remoteDataSource.getFoodsOnBuy(
                        accessToken,
                        "${date.grgYear}-${date.grgMonth}-${date.grgDay}"
                    )
                }
            )
        }
    }

    fun getProfile(accessToken: String): Flow<ApiCallResult<ProfileResponse>> {
        return flow {
            emit(
                safeApiCall { remoteDataSource.getProfile(accessToken) }
            )
        }
    }

    fun buyFood(
        accessToken: String,
        foodId: Int,
        mealTypeId: Int,
        price: Int,
        selfId: Int,
        date: String
    ): Flow<ApiCallResult<FoodOnBuy>> {
        return flow {
            emit(
                safeApiCall {
                    remoteDataSource.buyFood(
                        accessToken,
                        BuyFoodRequest(
                            foodId,
                            mealTypeId,
                            price,
                            selfId,
                            date
                        )
                    )
                }
            )
        }
    }

    fun sellFood(
        accessToken: String,
        mealId: Int,
        mealTypeId: Int,
        price: Int,
        date: String,
        selfId: Int
    ): Flow<ApiCallResult<SellResponse>> {
        return flow {
            emit(
                safeApiCall {
                    val sellRequest = SellRequest(
                        mealId,
                        mealTypeId,
                        price,
                        date,
                        selfId
                    )
                    remoteDataSource.sellFood(
                        accessToken,
                        sellRequest
                    )
                }
            )
        }
    }

    fun getReservedFoods(
        accessToken: String,
        date: PersianDate
    ): Flow<ApiCallResult<List<ReservedFood>>> {
        return flow {
            emit(
                safeApiCall {
                    val dateForServer = "${date.grgYear}-${date.grgMonth}-${date.grgDay}"
                    remoteDataSource.getReservedFoods(
                        accessToken,
                        dateForServer
                    )
                }
            )
        }
    }

    fun getOnSellFoods(
        accessToken: String,
        date: PersianDate
    ): Flow<ApiCallResult<List<OnSellFood>>> {
        return flow {
            emit(
                safeApiCall {
                    val dateForServer = "${date.grgYear}-${date.grgMonth}-${date.grgDay}"
                    remoteDataSource.getOnSellFoods(
                        accessToken,
                        dateForServer
                    )
                }
            )
        }
    }

    fun deleteSellItem(
        accessToken: String,
        foodID: String
    ): Flow<ApiCallResult<Any?>> {
        return flow {
            emit(
                safeApiCall {
                    remoteDataSource.deleteSellItem(
                        accessToken,
                        foodID
                    )
                }
            )
        }
    }

    fun deleteBuyItem(
        accessToken: String,
        foodID: String
    ): Flow<ApiCallResult<Any?>> {
        return flow {
            emit(
                safeApiCall {
                    remoteDataSource.deleteBuyItem(
                        accessToken,
                        foodID
                    )
                }
            )
        }
    }

    fun registerFcmToken(
        accessToken: String,
        fcmToken: String
    ): Flow<ApiCallResult<RegisterFcmResponse?>> {
        return flow {
            emit(
                safeApiCall {
                    val registerFcmRequest = RegisterFcmRequest(
                        fcmToken
                    )
                    remoteDataSource.registerFcmToken(
                        accessToken,
                        registerFcmRequest
                    )
                }
            )
        }
    }

}