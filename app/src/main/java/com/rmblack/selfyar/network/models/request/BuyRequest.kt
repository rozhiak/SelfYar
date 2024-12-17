package com.rmblack.selfyar.network.models.request

data class BuyFoodRequest(
    val mealId: Int,
    val mealTypeId: Int,
    val price: Int,
    val selfId: Int,
    val date: String
)