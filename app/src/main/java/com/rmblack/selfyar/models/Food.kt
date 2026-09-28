package com.rmblack.selfyar.models

import com.google.gson.annotations.SerializedName
import com.rmblack.selfyar.viewmodels.data.ButtonState

data class Food(
    @SerializedName("foodName")
    val name: String,
    val selfName: String,
    val meal: Meal,
    val status: FoodStatus,
    val btnState: ButtonState? = null,
    val consumed: Boolean,
    val date: String,
    val exchanged: Boolean,
    val foodId: Int,
    val forExchange: Boolean,
    val sold: Boolean,
    val forSale: Boolean,
    val forSaleOnSamad: Boolean,
    val mealTypeId: Int,
    val price: Int,
    val reserved: Boolean,
    val selfId: Int,
    val soldOnSamad: Boolean
)

enum class Meal(val code: Int) {
    LAUNCH(2),
    DINNER(3)
}

enum class FoodStatus {
    READY_TO_SALE,
    SOLD,
    BOUGHT,
    FINDING_BUYER,
    FINDING_SELLER
}