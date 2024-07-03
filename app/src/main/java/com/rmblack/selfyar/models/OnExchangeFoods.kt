package com.rmblack.selfyar.models

data class OnExchangeFoods(
    val firstFoodName: String,
    val secondFoodName: String,
    val firstSelfName: String,
    val secondSelfName: String,
    val status: OnExchangeFoodsStatus,
    val meal: Meal
)

enum class OnExchangeFoodsStatus {
    ON_EXCHANGE,
    EXCHANGED
}