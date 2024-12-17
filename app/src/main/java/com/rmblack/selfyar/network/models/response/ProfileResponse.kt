package com.rmblack.selfyar.network.models.response

data class ProfileResponse(
    val name: String,
    val token: String,
    val credit: Int,
    val cvv2: String
)