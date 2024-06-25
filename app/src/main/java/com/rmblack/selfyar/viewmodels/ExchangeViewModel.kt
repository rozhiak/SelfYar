package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ExchangeViewModel @Inject constructor(application: Application) :
    AndroidViewModel(application) {

    fun onLeftBtnClicked() {

    }

    fun onRightBtnClicked() {

    }

}