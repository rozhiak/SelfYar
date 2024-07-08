package com.rmblack.selfyar.network.api

import com.rmblack.selfyar.network.models.ApiCallResult
import retrofit2.Response

abstract class BaseApiResponse {

    suspend fun <T> safeApiCall(apiCall: suspend () -> Response<T>): ApiCallResult<T> {
        try {
            val response = apiCall()
            if (response.isSuccessful) {
                val body = response.body()

                body?.let {
                    return ApiCallResult.Success(body)
                }
            }
            return error("${response.code()} ${response.message()}")
        } catch (e: Exception) {
            return error(e.message ?: e.toString())
        }
    }

    private fun <T> error(errorMsg: String): ApiCallResult<T> {
        return ApiCallResult.Error("Api call failed: $errorMsg")
    }

}