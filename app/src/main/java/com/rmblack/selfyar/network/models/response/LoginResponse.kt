package com.rmblack.selfyar.network.models.response

import com.google.gson.annotations.SerializedName

data class LoginResponse(
    val message: String?,
    @SerializedName("access_token")
    val accessToken: String?,
    @SerializedName("refresh_token")
    val refreshToken: String?,
    val error: String?
)