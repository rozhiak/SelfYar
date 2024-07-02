package com.rmblack.selfyar.models

data class ExchangingFoods(
    val firstFoodName: String,
    val secondFoodName: String,
    val firstSelfName: String,
    val secondSelfName: String,
    val status: ExchangingFoodsStatus,
    val meal: Meal
)

enum class ExchangingFoodsStatus {
    ON_EXCHANGE,
    EXCHANGED
}