package com.rmblack.selfyar.network.models.response

import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.models.FoodStatus
import com.rmblack.selfyar.models.Meal
import com.rmblack.selfyar.viewmodels.data.ButtonState

data class OnSellFood(
    val besideFoodNames: String,
    val consumed: Boolean,
    val exchanged: Boolean,
    val foodId: Int,
    val foodNames: String?,
    val forExchange: Boolean,
    val forSale: Boolean,
    val forSaleOnSamad: Boolean,
    val mealTypeId: Int,
    val mealTypeName: String,
    val price: Int,
    val selfId: Int,
    val selfName: String,
    val sold: Boolean,
    val soldOnSamad: Boolean,
    val mealName: String
)

fun OnSellFood.convertToFood(): Food {
    return Food(
        name = mealName.substringBefore("+").trim(),
        selfName = selfName.substringAfter(" ").trim(),
        meal = if (mealTypeId == 1) Meal.LAUNCH else Meal.DINNER,
        status = if (sold) FoodStatus.SOLD else FoodStatus.FINDING_BUYER,
        btnState = ButtonState.Enabled("فروش"),
        consumed = consumed,
        date = "",
        exchanged = exchanged,
        foodId = foodId,
        forExchange = forExchange,
        sold = sold,
        forSale = forSale,
        forSaleOnSamad = forSaleOnSamad,
        mealTypeId = mealTypeId,
        price = price,
        reserved = true,
        selfId = selfId,
        soldOnSamad = soldOnSamad
    )
}