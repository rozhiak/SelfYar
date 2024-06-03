package com.rmblack.selfyar.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.rmblack.selfyar.viewmodels.data.SpinnerDataState

class BuyViewModel : ViewModel() {

    val selectedDay = MutableLiveData("شنبه")

    val selfNames = MutableLiveData<SpinnerDataState<List<String>>>(SpinnerDataState.Loading())

    fun onRefreshSwiped() {

    }

    fun onRightBtnClicked() {

    }

    fun onLeftBtnClicked() {

    }
}