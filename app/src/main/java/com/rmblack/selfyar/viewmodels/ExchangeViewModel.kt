package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.rmblack.selfyar.R
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.models.FoodStatus
import com.rmblack.selfyar.models.Meal
import com.rmblack.selfyar.models.OnExchangeFoods
import com.rmblack.selfyar.models.OnExchangeFoodsStatus
import com.rmblack.selfyar.utils.PreferencesKeys.ACCESS_TOKEN_KEY
import com.rmblack.selfyar.utils.dataStore
import com.rmblack.selfyar.viewmodels.data.ButtonState
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import saman.zamani.persiandate.PersianDate
import javax.inject.Inject
import kotlin.random.Random

@HiltViewModel
class ExchangeViewModel @Inject constructor(application: Application) :
    AndroidViewModel(application) {

    enum class ExchangeButtonText(val text: String) {
        EXCHANGE("تعویض"),
        LOADING("کمی صبر... ")
    }

    val selectedDate = MutableLiveData(PersianDate(System.currentTimeMillis()))

    val dayOfMonth = MutableLiveData<String>()

    val month = MutableLiveData<String>()

    val day = MutableLiveData<String>()

    val exchangeableFoods = MutableLiveData<DataState<List<Food>>>(DataState.Loading())

    val exchangeBtnState =
        MutableLiveData<ButtonState>(ButtonState.Enabled(ExchangeButtonText.EXCHANGE.text))

    // Self properties
    val selfNames = MutableLiveData<DataState<List<String>>>(DataState.Loading())

    val selectedSelfPos = MutableLiveData<Int>()

    val selfIcon: Int = R.drawable.ic_self

    // Exchangeable Foods properties (For spinner)
    val foodNames = MutableLiveData<DataState<List<String>>>(DataState.Loading())

    val selectedFoodPos = MutableLiveData<Int>()

    val foodIcon: Int = R.drawable.ic_food

    val onExchangeFoods = MutableLiveData<DataState<List<OnExchangeFoods>>>(DataState.Loading())

    // Just for test
    init {
        viewModelScope.launch {
            delay(3000)
            exchangeableFoods.value = DataState.Success(generateDummyFoodList(3))

            selfNames.value =
                DataState.Success(listOf("پردیس سیدخندان", "دانشکده هوافضا", "دانشکده علوم"))

            foodNames.value =
                DataState.Success(listOf("چلو ماهیچه", "خوراک گردن", "دنده کبابی"))

            onExchangeFoods.value =
                DataState.Success(generateDummyOnExchangeFoodsList(5))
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

    private fun generateDummyOnExchangeFoodsList(size: Int): List<OnExchangeFoods> {
        val dummyOnExchangeFoodsList = mutableListOf<OnExchangeFoods>()

        for (i in 0 until size) {
            val firstFoodName = "Food ${i * 2 + 1}"
            val secondFoodName = "Food ${i * 2 + 2}"
            val firstSelfName = "Self Name ${i * 2 + 1}"
            val secondSelfName = "Self Name ${i * 2 + 2}"
            val meal = if (Random.nextBoolean()) Meal.LAUNCH else Meal.DINNER
            val status =
                if (Random.nextBoolean()) OnExchangeFoodsStatus.ON_EXCHANGE else OnExchangeFoodsStatus.EXCHANGED

            val onExchangeFood = OnExchangeFoods(
                firstFoodName = firstFoodName,
                secondFoodName = secondFoodName,
                firstSelfName = firstSelfName,
                secondSelfName = secondSelfName,
                status = status,
                meal = meal
            )

            dummyOnExchangeFoodsList.add(onExchangeFood)
        }

        return dummyOnExchangeFoodsList
    }
    //

    suspend fun getAccessToken(): String {
        val preferences = getApplication<Application>().dataStore.data.first()
        return preferences[ACCESS_TOKEN_KEY] ?: ""
    }

    fun goToNextDay() {
        selectedDate.value = selectedDate.value?.addDay()
    }

    fun goToPreviousDay() {
        selectedDate.value = selectedDate.value?.subDay()
    }

}