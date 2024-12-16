package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.rmblack.selfyar.network.models.ApiCallResult
import com.rmblack.selfyar.repository.Repository
import com.rmblack.selfyar.utils.PreferencesKeys.ACCESS_TOKEN_KEY
import com.rmblack.selfyar.utils.dataStore
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    application: Application,
    private val repository: Repository
) :
    AndroidViewModel(application) {

    val tokenNumbers = MutableLiveData<DataState<String>>(DataState.Loading())

    val username = MutableLiveData<String>()

    // just for test
    init {
        viewModelScope.launch {
            username.value = "آرین دلیری"
            delay(4000)
            tokenNumbers.value = DataState.Success("15")
        }
    }
    //

    suspend fun getAccessToken(): String {
        val preferences = getApplication<Application>().dataStore.data.first()
        return preferences[ACCESS_TOKEN_KEY] ?: ""
    }

    fun getProfile() {
        viewModelScope.launch {
            repository.getProfile(getAccessToken()).collect { res ->
                when (res) {
                    is ApiCallResult.Error -> {}
                    is ApiCallResult.Loading -> {}

                    is ApiCallResult.Success -> {
                        username.value = res.data?.firstName + " " + res.data?.lastName
                    }
                }
            }
        }
    }

}