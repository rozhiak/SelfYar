package com.rmblack.selfyar.models

data class Food(
    val name: String,
    val selfName: String,
    val meal: Meal,
    val status: FoodStatus
)

enum class Meal {
    LAUNCH,
    DINNER
}

enum class FoodStatus {
    READY_TO_SALE,
    LOADING,
    SOLED,
    FINDING_BUYER
}