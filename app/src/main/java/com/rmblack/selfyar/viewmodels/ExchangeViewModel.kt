package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ExchangeViewModel @Inject constructor(application: Application) :
    AndroidViewModel(application) {

    val selectedDay = MutableLiveData("شنبه")

    fun onLeftBtnClicked() {

    }

    fun onRightBtnClicked() {

    }

}