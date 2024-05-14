package com.rmblack.selfyar.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class BuyViewModel : ViewModel() {

    val selectedDay = MutableLiveData("شنبه")

    fun onRefreshSwiped() {

    }

    fun onRightBtnClicked() {

    }

    fun onLeftBtnClicked() {

    }
}