package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.datastore.preferences.core.edit
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.rmblack.selfyar.network.models.ApiCallResult
import com.rmblack.selfyar.repository.Repository
import com.rmblack.selfyar.utils.PreferencesKeys.ACCESS_TOKEN_KEY
import com.rmblack.selfyar.utils.dataStore
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    application: Application,
    private val repository: Repository
) :
    AndroidViewModel(application) {

    val name = MutableLiveData("----")

    val universityName = MutableLiveData("------------")

    val tokenNum = MutableLiveData<DataState<String>>(DataState.Loading())

    val samadCreditAmount = MutableLiveData<DataState<String>>(DataState.Loading())

    val samadSecondPassState = MutableLiveData<DataState<String>>(DataState.Loading())

    lateinit var samadSecondPass: String

    private suspend fun getAccessToken(): String {
        val preferences = getApplication<Application>().dataStore.data.first()
        return preferences[ACCESS_TOKEN_KEY] ?: ""
    }

    fun fetchProfileInfo() {
        viewModelScope.launch {
            val responseFlow = repository.getProfile(getAccessToken())
            responseFlow.collect { response ->
                when (response) {
                    is ApiCallResult.Error -> {}
                    is ApiCallResult.Loading -> {
                        samadCreditAmount.value = DataState.Loading()
                        samadSecondPassState.value = DataState.Loading()
                    }

                    is ApiCallResult.Success -> {
                        response.data?.let {
                            name.value = it.name
                            universityName.value = "دانشگاه خواجه نصیرالدین طوسی"
                            samadCreditAmount.value = DataState.Success(it.credit.toString())
                            samadSecondPassState.value = DataState.Success("●●●●")
                            samadSecondPass = it.cvv2
                        }
                    }
                }
            }
        }
    }

    fun onLogout() {
        val dataStore = getApplication<Application>().dataStore

        runBlocking {
            dataStore.edit { preferences ->
                preferences.clear()
            }
        }
    }

}