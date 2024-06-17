package com.rmblack.selfyar.models

import com.rmblack.selfyar.viewmodels.data.ButtonState

data class Food(
    val name: String,
    val selfName: String,
    val meal: Meal,
    val status: FoodStatus,
    val btnState: ButtonState = ButtonState.Enabled
)

enum class Meal {
    LAUNCH,
    DINNER
}

enum class FoodStatus {
    READY_TO_SALE,
    SOLED,
    FINDING_BUYER
}