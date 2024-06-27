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
class ExchangeViewModel @Inject constructor(application: Application) :
    AndroidViewModel(application) {

    enum class ExchangeButtonText(val text: String) {
        EXCHANGE("تعویض"),
        LOADING("کمی صبر... ")
    }

    val selectedDay = MutableLiveData("شنبه")

    val exchangeableFoods = MutableLiveData<DataState<List<Food>>>(DataState.Loading())

    val exchangeBtnState =
        MutableLiveData<ButtonState>(ButtonState.Enabled(ExchangeButtonText.EXCHANGE.text))

    // Self properties
    val selfNames = MutableLiveData<DataState<List<String>>>(DataState.Loading())

    val selectedSelfPos = MutableLiveData<Int>()

    val selfIcon: Int = R.drawable.ic_self

    // Food properties
    val foodNames = MutableLiveData<DataState<List<String>>>(DataState.Loading())

    val selectedFoodPos = MutableLiveData<Int>()

    val foodIcon: Int = R.drawable.ic_food

    fun onLeftBtnClicked() {

    }

    fun onRightBtnClicked() {

    }

    fun onExchangeBtnClicked() {
        exchangeBtnState.value = ButtonState.Loading(ExchangeButtonText.LOADING.text)

        // Delete this code
        viewModelScope.launch {
            delay(3000)
            exchangeBtnState.value = ButtonState.Enabled(ExchangeButtonText.EXCHANGE.text)
        }
        //
    }

    // Just for test
    init {
        viewModelScope.launch {
            delay(3000)
            exchangeableFoods.value = DataState.Success(generateDummyFoodList(3))

            selfNames.value =
                DataState.Success(listOf("پردیس سیدخندان", "دانشکده هوافضا", "دانشکده علوم"))

            foodNames.value =
                DataState.Success(listOf("چلو ماهیچه", "خوراک گردن", "دنده کبابی"))
        }
    }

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