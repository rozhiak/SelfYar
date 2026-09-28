package com.rmblack.selfyar.network.models.response

data class SellResponse(
    val bought: Boolean,
    val boughtFrom: Int,
    val code: String,
    val date: String,
    val id: Int,
    val mealId: Int,
    val mealName: String,
    val mealTypeId: Int,
    val mealTypeName: String,
    val price: Int,
    val selfId: Int,
    val user: Int
)