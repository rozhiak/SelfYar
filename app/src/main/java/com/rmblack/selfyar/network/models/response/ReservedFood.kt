package com.rmblack.selfyar.network.models.response

import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.models.FoodStatus
import com.rmblack.selfyar.models.Meal
import com.rmblack.selfyar.viewmodels.data.ButtonState

data class ReservedFood(
    val consumed: Boolean,
    val selfId: Int,
    val selfName: String,
    val mealTypeId: Int,
    val foodId: Int,
    val foodNames: String,
    val besideFoodNames: String,
    val forSale: Boolean,
    val sold: Boolean,
    val price: Int,
    val mealTypeName: String,
    val forSaleOnSamad: Boolean,
    val soldOnSamad: Boolean,
    val forExchange: Boolean,
    val exchanged: Boolean,
    val btnState: ButtonState? = null
)

fun ReservedFood.convertToFood(): Food {
    return Food(
        name = foodNames.substringBefore("+").trim(),
        meal = if (mealTypeId == 2) Meal.LAUNCH else Meal.DINNER,
        status = FoodStatus.READY_TO_SALE,
        btnState = ButtonState.Enabled("فروش"),
        date = "",
        exchanged = exchanged,
        foodId = foodId,
        forExchange = forExchange,
        sold = sold,
        forSale = forSale,
        forSaleOnSamad = forSaleOnSamad,
        price = price,
        reserved = true,
        soldOnSamad = soldOnSamad,
        selfName = selfName.substringAfter(" ").trim(),
        consumed = consumed,
        mealTypeId = mealTypeId,
        selfId = selfId
    )
}