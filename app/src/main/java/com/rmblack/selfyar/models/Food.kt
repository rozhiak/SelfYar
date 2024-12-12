package com.rmblack.selfyar.models

import com.rmblack.selfyar.viewmodels.data.ButtonState

data class Food(
    val name: String,
    val selfName: String,
    val meal: Meal,
    val status: FoodStatus,
    val btnState: ButtonState? = null
)

enum class Meal(val type: Int) {
    LAUNCH(2),
    DINNER(3)
}

enum class FoodStatus {
    READY_TO_SALE,
    SOLD,
    FINDING_BUYER,
    FINDING_SELLER
}