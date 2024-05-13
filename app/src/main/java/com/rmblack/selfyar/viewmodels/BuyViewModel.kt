package com.rmblack.selfyar.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class BuyViewModel : ViewModel() {

    val selectedDay = MutableLiveData("شنبه")

    val isLoading = MutableLiveData(false)

    fun onRefreshSwiped() {
        isLoading.value = true

        // TO Delete : Just for test
        viewModelScope.launch {
            delay(2500)
            isLoading.value = false
        }
        //
    }

    fun onRightBtnClicked() {

    }

    fun onLeftBtnClicked() {

    }
}