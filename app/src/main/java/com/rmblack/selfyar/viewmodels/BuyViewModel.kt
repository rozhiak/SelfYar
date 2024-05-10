package com.rmblack.selfyar.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class BuyViewModel : ViewModel() {

    val selectedDay = MutableStateFlow("شنبه")

    val isLoading = MutableStateFlow(false)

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