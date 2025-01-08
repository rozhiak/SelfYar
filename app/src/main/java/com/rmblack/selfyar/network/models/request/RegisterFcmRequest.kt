package com.rmblack.selfyar.network.models.request

import com.google.gson.annotations.SerializedName

data class RegisterFcmRequest(
    @SerializedName("registration_id")
    val registrationId: String,
    val active: Boolean = true,
    val type: String = Type.ANDROID.value
)

enum class Type (val value: String) {
    ANDROID("android"),
    IOS("ios")
}