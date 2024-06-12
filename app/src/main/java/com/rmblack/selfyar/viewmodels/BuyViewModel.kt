package com.rmblack.selfyar.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rmblack.selfyar.R
import com.rmblack.selfyar.viewmodels.data.SpinnerDataState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class BuyViewModel : ViewModel() {

    val selectedDay = MutableLiveData("شنبه")

    //Self properties
    val selfNames = MutableLiveData<SpinnerDataState<List<String>>>(SpinnerDataState.Loading())

    val selectedSelfPos = MutableLiveData<Int>()

    val selfIcon: Int = R.drawable.ic_self

    //Meal properties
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

    // Just for test
    init {
        viewModelScope.launch {
            selfNames.value =
                SpinnerDataState.Success(listOf("پردیس سیدخندان", "دانشکده هوافضا", "دانشکده علوم"))
        }
    }
    //

    fun onRefreshSwiped() {

    }

    fun onRightBtnClicked() {

    }

    fun onLeftBtnClicked() {

    }
}