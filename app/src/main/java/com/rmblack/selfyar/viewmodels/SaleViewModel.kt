package com.rmblack.selfyar.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.models.FoodStatus
import com.rmblack.selfyar.models.Meal
import com.rmblack.selfyar.models.SaleFragmentContent
import com.rmblack.selfyar.network.data.NetworkResult
import com.rmblack.selfyar.viewmodels.data.DataState
import kotlin.random.Random

class SaleViewModel : ViewModel() {

    init {
        fetchData()
    }

    // TODO define a property named saleFragmentContent which comes from server and contains information of all page and refreshing is based on this
    val saleFragmentContent = MutableLiveData<NetworkResult<SaleFragmentContent>>()

    val selectedDay = MutableLiveData("شنبه")

    val salableFoods = MutableLiveData<DataState<List<Food>>>(DataState.Loading())

    val solingFoods = MutableLiveData<DataState<List<Food>>>(DataState.Loading())

    fun onRefreshSwiped() {

    }

    private fun fetchData() {

    }

    fun onRightBtnClicked() {

    }

    fun onLeftBtnClicked() {

    }

    // Just for tests
    private fun generateDummyFoodList(size: Int): List<Food> {
        val dummyFoodList = mutableListOf<Food>()

        for (i in 0 until size) {
            val name = "Food ${i + 1}"
            val selfName = "Self Name ${i + 1}"
            val meal = if (Random.nextBoolean()) Meal.LAUNCH else Meal.DINNER
            val status = generateRandomFoodStatus()
            val food = Food(name, selfName, meal, status)
            dummyFoodList.add(food)
        }

        return dummyFoodList
    }

    private fun generateRandomFoodStatus(): FoodStatus {
        return when (Random.nextInt(4)) {
            0 -> FoodStatus.READY_TO_SALE
            1 -> FoodStatus.LOADING
            2 -> FoodStatus.SOLED
            else -> FoodStatus.FINDING_BUYER
        }
    }
    //

}