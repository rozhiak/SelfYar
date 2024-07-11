package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(application: Application) :
    AndroidViewModel(application) {

    val tokenNumbers = MutableLiveData("----")

    val username = MutableLiveData("---- ----")

    // just for test
    init {
        viewModelScope.launch {
            delay(4000)
            tokenNumbers.value = "15"
            username.value = "امیرحسین صیفوری"
        }
    }
    //

}