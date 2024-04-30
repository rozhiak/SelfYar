package com.rmblack.selfyar.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class BuyViewModel : ViewModel() {

    private val _selectedDay = MutableStateFlow("شنبه")

    val selectedDay = _selectedDay.asStateFlow()

    fun onRightBtnClicked() {

    }

    fun onLeftBtnClicked() {

    }
}