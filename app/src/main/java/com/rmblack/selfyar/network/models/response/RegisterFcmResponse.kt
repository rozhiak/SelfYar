package com.rmblack.selfyar.network.models.response

import com.google.gson.annotations.SerializedName

data class RegisterFcmResponse(
    @SerializedName("registration_id")
    val registrationId: String?,
    val active: Boolean?,
    val type: String?
)
