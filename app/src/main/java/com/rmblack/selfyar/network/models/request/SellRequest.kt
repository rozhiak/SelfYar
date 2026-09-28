package com.rmblack.selfyar.network.models.request

data class SellRequest(
    val mealId: Int,
    val mealTypeId: Int,
    val price: Int,
    val date: String,
    val selfId: Int
)
