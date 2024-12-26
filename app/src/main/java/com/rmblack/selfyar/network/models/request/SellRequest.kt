package com.rmblack.selfyar.network.models.request

data class SellRequest(
    val mealId: Int,
    val mealTypeId: Int,
    val date: String
)
