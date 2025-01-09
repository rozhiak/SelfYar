package com.rmblack.selfyar.network.models.response

import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.models.FoodStatus
import com.rmblack.selfyar.models.Meal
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
    val code: String,
    val selfName: String
)

fun FoodOnBuy.convertToFood(): Food {
    return createDummyFood().copy(
        name = mealName.substringBefore("+").trim(),
        selfName = selfName.substringAfter(" ").trim(),
        status = if (bought) FoodStatus.BOUGHT else FoodStatus.FINDING_SELLER,
        meal = if (mealTypeId == Meal.LAUNCH.code) Meal.LAUNCH else Meal.DINNER
    )
}