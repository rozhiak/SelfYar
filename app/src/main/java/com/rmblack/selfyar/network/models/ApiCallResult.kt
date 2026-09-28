package com.rmblack.selfyar.network.models

sealed class ApiCallResult<T>(
    val data: T? = null,
    val msg: String? = null
) {

    class Success<T>(data: T?) : ApiCallResult<T>(data)

    class Error<T>(msg: String, data: T? = null) : ApiCallResult<T>(data, msg)

    class Loading<T> : ApiCallResult<T>()

}