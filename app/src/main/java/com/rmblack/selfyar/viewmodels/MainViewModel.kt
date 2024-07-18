package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(application: Application) :
    AndroidViewModel(application) {

    val tokenNumbers = MutableLiveData<DataState<String>>(DataState.Loading())

    val username = MutableLiveData<String>()

    // just for test
    init {
        viewModelScope.launch {
            username.value = "امیرحسین صیفوری"
            delay(4000)
            tokenNumbers.value = DataState.Success("15")
        }
    }
    //

}