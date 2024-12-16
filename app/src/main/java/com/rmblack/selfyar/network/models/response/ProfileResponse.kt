package com.rmblack.selfyar.network.models.response

import com.google.gson.annotations.SerializedName

data class ProfileResponse(
    @SerializedName("access_token") val accessToken: String? = null,
    @SerializedName("refresh_token") val refreshToken: String? = null,
    @SerializedName("token_type") val tokenType: String? = null,
    @SerializedName("expires_in") val expiresIn: Int? = null,
    @SerializedName("scope") val scope: String? = null,
    @SerializedName("user_id") val userId: Int? = null,
    @SerializedName("first_name") val firstName: String? = null,
    @SerializedName("last_name") val lastName: String? = null,
    @SerializedName("national_code") val nationalCode: String? = null,
    @SerializedName("jti") val jti: String? = null
)