package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.rmblack.selfyar.R
import com.rmblack.selfyar.repository.Repository
import com.rmblack.selfyar.viewmodels.data.ButtonState
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    application: Application,
    private val repository: Repository
) : AndroidViewModel(application) {

    enum class EnterButtonText(val text: String) {
        ENTER("ورود"),
        LOADING("کمی صبر... ")
    }

    val enterBtnState = MutableLiveData<ButtonState>(ButtonState.Enabled(EnterButtonText.ENTER.text))

    // University spinner properties
    val universityNames = MutableLiveData<DataState<List<String>>>(DataState.Success(listOf("خواجه نصیرالدین طوسی")))

    val selectedUniversityPos = MutableLiveData(0)

    val universityIcon: Int = R.drawable.ic_university
    // End of university spinner properties

    val username = MutableLiveData<String>()

    val password = MutableLiveData<String>()

    fun login() {
        viewModelScope.launch {
            // TODO - should be completed
        }
    }

}