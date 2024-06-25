package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.rmblack.selfyar.R
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.models.FoodStatus
import com.rmblack.selfyar.models.Meal
import com.rmblack.selfyar.viewmodels.data.ButtonState
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.random.Random

@HiltViewModel
class BuyViewModel @Inject constructor(application: Application) : AndroidViewModel(application) {

    enum class BuyButtonText(val text: String) {
        BUY("خرید"),
        LOADING("کمی صبر... ")
    }

    val selectedDay = MutableLiveData("شنبه")

    val buyBtnState = MutableLiveData<ButtonState>(ButtonState.Enabled(BuyButtonText.BUY.text))

    val foodsOnBuy = MutableLiveData<DataState<List<Food>>>(DataState.Loading())

    // Self properties
    val selfNames = MutableLiveData<DataState<List<String>>>(DataState.Loading())

    val selectedSelfPos = MutableLiveData<Int>()

    val selfIcon: Int = R.drawable.ic_self

    // Meal properties
    val mealNames = MutableLiveData<DataState<List<String>>>(DataState.Loading())

    val selectedMealPos = MutableLiveData<Int>()

    val mealIcon: Int = R.drawable.ic_sun_moon

    // Food properties
    val foodNames = MutableLiveData<DataState<List<String>>>(DataState.Loading())

    val selectedFoodPos = MutableLiveData<Int>()

    val foodIcon: Int = R.drawable.ic_food

    // Just for test
    init {
        viewModelScope.launch {
            delay(2500)

            selfNames.value =
                DataState.Success(listOf("پردیس سیدخندان", "دانشکده هوافضا", "دانشکده علوم"))

            foodNames.value =
                DataState.Success(listOf("چلو ماهیچه", "خوراک گردن", "دنده کبابی"))

            mealNames.value = DataState.Success(
                listOf(
                    "ناهار",
                    "شام"
                )
            )

            foodsOnBuy.value = DataState.Success(generateDummyFoodList(5))
        }
    }
    //

    fun onRefreshSwiped() {

    }

    fun onRightBtnClicked() {

    }

    fun onLeftBtnClicked() {

    }

    fun onBuyBtnClicked() {
        buyBtnState.value = ButtonState.Loading(BuyButtonText.LOADING.text)

        // Delete this code
        viewModelScope.launch {
            delay(3000)
            buyBtnState.value = ButtonState.Enabled(BuyButtonText.BUY.text)
        }
        //
    }

    // Just for test
    private fun generateDummyFoodList(size: Int): List<Food> {
        val dummyFoodList = mutableListOf<Food>()

        for (i in 0 until size) {
            val name = "Food ${i + 1}"
            val selfName = "Self Name ${i + 1}"
            val meal = if (Random.nextBoolean()) Meal.LAUNCH else Meal.DINNER
            val status = FoodStatus.FINDING_SELLER
            val food = Food(name, selfName, meal, status)
            dummyFoodList.add(food)
        }

        return dummyFoodList
    }
    //

}