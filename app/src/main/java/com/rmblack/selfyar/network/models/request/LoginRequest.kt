package com.rmblack.selfyar.network.models.request

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    @SerializedName("student_id")
    val studentID: String,
    val password: String
)
