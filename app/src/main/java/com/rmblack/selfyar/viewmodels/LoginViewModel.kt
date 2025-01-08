package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.google.firebase.messaging.FirebaseMessaging
import com.rmblack.selfyar.R
import com.rmblack.selfyar.network.models.ApiCallResult
import com.rmblack.selfyar.network.models.response.LoginResponse
import com.rmblack.selfyar.repository.Repository
import com.rmblack.selfyar.utils.PreferencesKeys.ACCESS_TOKEN_KEY
import com.rmblack.selfyar.utils.PreferencesKeys.REFRESH_TOKEN_KEY
import com.rmblack.selfyar.utils.dataStore
import com.rmblack.selfyar.viewmodels.data.ButtonState
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import javax.inject.Inject
import kotlin.coroutines.resume

@HiltViewModel
class LoginViewModel @Inject constructor(
    application: Application,
    private val repository: Repository
) : AndroidViewModel(application) {

    enum class EnterButtonText(val text: String) {
        ENTER("ورود"),
        LOADING("کمی صبر... ")
    }

    val enterBtnState =
        MutableLiveData<ButtonState>(ButtonState.Enabled(EnterButtonText.ENTER.text))

    // University spinner properties
    val universityNames =
        MutableLiveData<DataState<List<String>>>(DataState.Success(listOf("خواجه نصیرالدین طوسی")))

    val selectedUniversityPos = MutableLiveData(1)

    val universityIcon: Int = R.drawable.ic_university
    // End of university spinner properties

    val username = MutableLiveData<String>()

    val password = MutableLiveData<String>()

    private val _loginState = MutableSharedFlow<Boolean>()
    val loginState = _loginState.asSharedFlow()

    private val _errorMsg = MutableSharedFlow<String?>()
    val errorMsg = _errorMsg.asSharedFlow()

    private fun triggerErrorMsg(errorMsg: String?) {
        viewModelScope.launch {
            _errorMsg.emit(errorMsg)
        }
    }

    private fun triggerLoginState(state: Boolean) {
        viewModelScope.launch {
            _loginState.emit(state)
        }
    }

    fun login() {
        if (username.value.isNullOrBlank()) {
            triggerErrorMsg("شماره دانشجویی نمی تواند خالی باشد")
            enterBtnState.value = ButtonState.Enabled(EnterButtonText.ENTER.text)
            return
        }
        if (password.value.isNullOrBlank()) {
            triggerErrorMsg("رمز عبور نمی تواند خالی باشد")
            enterBtnState.value = ButtonState.Enabled(EnterButtonText.ENTER.text)
            return
        }
        viewModelScope.launch {
            repository.login(username.value!!, password.value!!).collect { state ->
                when (state) {
                    is ApiCallResult.Error -> {
                        if (state.msg == "400 ")
                            triggerErrorMsg("نام کاربری یا رمز عبور اشتباه است.")
                        enterBtnState.value = ButtonState.Enabled(EnterButtonText.ENTER.text)
                    }

                    is ApiCallResult.Loading -> {}
                    is ApiCallResult.Success -> {
                        val accessToken = state.data?.accessToken
                        val refreshToken = state.data?.refreshToken
                        if (accessToken != null && refreshToken != null) {
                            saveTokens(accessToken, refreshToken)
                            handleFcmToken(accessToken)
                            triggerLoginState(true)
                        } else {
                            triggerErrorMsg("مشکلی در ارتباط با سرور پیش آمده است.")
                        }
                    }
                }
            }
        }
    }

    private suspend fun saveTokens(
        accessToken: String,
        refreshToken: String
    ) {
        saveToDataStore(accessToken, ACCESS_TOKEN_KEY)
        saveToDataStore(refreshToken, REFRESH_TOKEN_KEY)
    }

    private suspend fun handleFcmToken(accessToken: String) {
        val fcmToken = suspendCancellableCoroutine { continuation ->
            FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
                if (task.isComplete)
                    continuation.resume(task.result)
                else
                    continuation.resume(null)
            }
        }
        fcmToken?.let {
            sendFcmTokenToServer(accessToken, fcmToken)
        }
    }

    private suspend fun sendFcmTokenToServer(
        accessToken: String,
        fcmToken: String
    ) {
        repository.registerFcmToken(
            accessToken,
            fcmToken
        ).collect {}
    }

    private suspend fun saveToDataStore(
        value: String,
        key: Preferences.Key<String>
    ) {
        getApplication<Application>().dataStore.edit { preferences ->
            preferences[key] = value
        }
    }

}