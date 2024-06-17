package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.models.FoodStatus
import com.rmblack.selfyar.models.Meal
import com.rmblack.selfyar.models.SaleFragmentContent
import com.rmblack.selfyar.viewmodels.data.ButtonState
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.random.Random

@HiltViewModel
class SaleViewModel @Inject constructor(application: Application) : AndroidViewModel(application) {

    init {
        fetchData()
    }

//    val saleServerData = MutableLiveData<NetworkResult<>>()

    val selectedDayContents = MutableLiveData<DataState<SaleFragmentContent>>(DataState.Loading())

    val selectedDay = MutableLiveData("شنبه")

    val salableFoods = MutableLiveData<DataState<List<Food>>>()

    val foodsOnSale = MutableLiveData<DataState<List<Food>>>()

    val isRefreshing = MutableLiveData(false)

    fun onRefreshSwiped() {

    }

    private fun fetchData() {
        // Just for test
        viewModelScope.launch {
            delay(3000)
            selectedDayContents.value = DataState.Success(generateDummySaleContent())
        }
        //
    }

    fun onRightBtnClicked() {

    }

    fun onLeftBtnClicked() {

    }

    // Just for tests
    private fun generateDummySaleContent(): SaleFragmentContent {
        val salableFoods = generateDummyFoodList(5)
        val onSaleFood = generateDummyFoodList(5)
        return SaleFragmentContent(
            salableFoods,
            onSaleFood
        )
    }

    private fun generateDummyFoodList(size: Int): List<Food> {
        val dummyFoodList = mutableListOf<Food>()

        for (i in 0 until size) {
            val name = "Food ${i + 1}"
            val selfName = "Self Name ${i + 1}"
            val meal = if (Random.nextBoolean()) Meal.LAUNCH else Meal.DINNER
            val status = generateRandomFoodStatus()
            val food = Food(name, selfName, meal, status, ButtonState.Enabled("فروش"))
            dummyFoodList.add(food)
        }

        return dummyFoodList
    }

    private fun generateRandomFoodStatus(): FoodStatus {
        return when (Random.nextInt(3)) {
            0 -> FoodStatus.READY_TO_SALE
            1 -> FoodStatus.SOLED
            else -> FoodStatus.FINDING_BUYER
        }
    }
    //

}