package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.rmblack.selfyar.utils.PreferencesKeys.ACCESS_TOKEN_KEY
import com.rmblack.selfyar.utils.dataStore
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(application: Application) :
    AndroidViewModel(application) {

    val name = MutableLiveData<String>()

    val universityName = MutableLiveData<String>()

    val tokenNum = MutableLiveData<DataState<String>>(DataState.Loading())

    val samadCreditAmount = MutableLiveData<DataState<String>>(DataState.Loading())

    val samadSecondPassState = MutableLiveData<DataState<String>>(DataState.Loading())

    lateinit var samadSecondPass : String

    // just for test
    init {
        viewModelScope.launch {
            name.value = "آرین دلیری"
            universityName.value = "دانشگاه خواجه نصیرالدین طوسی"
            delay(6000)
            tokenNum.value = DataState.Success("15")
            samadCreditAmount.value = DataState.Success("20000")

            // when password comes from server:
            samadSecondPassState.value = DataState.Success("●●●●")
            samadSecondPass = "1572"
        }
    }
    //

    suspend fun getAccessToken(): String {
        val preferences = getApplication<Application>().dataStore.data.first()
        return preferences[ACCESS_TOKEN_KEY] ?: ""
    }

}