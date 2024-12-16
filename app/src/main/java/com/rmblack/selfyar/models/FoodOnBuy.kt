package com.rmblack.selfyar.models

import com.rmblack.selfyar.utils.SnackBarUtil.createDummyFood

data class FoodOnBuy(
    val id: Int,
    val user: Int,
    val mealId: Int,
    val mealName: String,
    val mealTypeId: Int,
    val mealTypeName: String,
    val bought: Boolean,
    val boughtFrom: Int,
    val price: Int,
    val date: String,
    val selfId: Int,
    val code: String
)

fun FoodOnBuy.convertToFood(): Food {
    return createDummyFood().copy(
        name = mealName,
        selfName = selfId.toString(),
        status = if (bought) FoodStatus.BOUGHT else FoodStatus.FINDING_BUYER,
        meal = if (mealTypeId == Meal.LAUNCH.code) Meal.LAUNCH else Meal.DINNER
    )
}