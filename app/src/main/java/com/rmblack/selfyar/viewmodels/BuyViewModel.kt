package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.rmblack.selfyar.R
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.viewmodels.data.ButtonState
import com.rmblack.selfyar.viewmodels.data.DataState
import com.rmblack.selfyar.viewmodels.data.SpinnerDataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BuyViewModel @Inject constructor(application: Application) : AndroidViewModel(application) {

    val selectedDay = MutableLiveData("شنبه")

    val buyBtnState = MutableLiveData<ButtonState>(ButtonState.Enabled(BuyButtonText.BUY.text))

    val foodsOnBuy = MutableLiveData<DataState<List<Food>>>()

    // Self properties
    val selfNames = MutableLiveData<SpinnerDataState<List<String>>>(SpinnerDataState.Loading())

    val selectedSelfPos = MutableLiveData<Int>()

    val selfIcon: Int = R.drawable.ic_self

    // Meal properties
    val mealNames = MutableLiveData<SpinnerDataState<List<String>>>(
        SpinnerDataState.Success(
            listOf(
                "ناهار",
                "شام"
            )
        )
    )

    val selectedMealPos = MutableLiveData<Int>()

    val mealIcon: Int = R.drawable.ic_sun_moon

    // Food properties
    val foodNames = MutableLiveData<SpinnerDataState<List<String>>>(SpinnerDataState.Loading())

    val selectedFoodPos = MutableLiveData<Int>()

    val foodIcon: Int = R.drawable.ic_food

    // Just for test
    init {
        viewModelScope.launch {
            selfNames.value =
                SpinnerDataState.Success(listOf("پردیس سیدخندان", "دانشکده هوافضا", "دانشکده علوم"))

            foodNames.value =
                SpinnerDataState.Success(listOf("چلو ماهیچه", "خوراک گردن", "دنده کبابی"))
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

}

enum class BuyButtonText(val text: String) {
    BUY("خرید"),
    LOADING("کمی صبر... ")
}