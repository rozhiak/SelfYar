package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.models.FoodStatus
import com.rmblack.selfyar.models.Meal
import com.rmblack.selfyar.utils.PreferencesKeys.ACCESS_TOKEN_KEY
import com.rmblack.selfyar.utils.dataStore
import com.rmblack.selfyar.viewmodels.data.ButtonState
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import saman.zamani.persiandate.PersianDate
import javax.inject.Inject
import kotlin.random.Random

@HiltViewModel
class SaleViewModel @Inject constructor(application: Application) : AndroidViewModel(application) {

    init {
        fetchData()
    }

    enum class SaleButtonText(val text: String) {
        SALE("فروش"),
        LOADING("کمی صبر... ")
    }

    val selectedDate = MutableLiveData(PersianDate(System.currentTimeMillis()))

    val dayOfMonth = MutableLiveData<String>()

    val month = MutableLiveData<String>()

    val day = MutableLiveData<String>()

    val salableFoods = MutableLiveData<DataState<List<Food>>>(DataState.Loading())

    val foodsOnSale = MutableLiveData<DataState<List<Food>>>(DataState.Loading())

    fun updateFoodButtonState(index: Int, newBtnState: ButtonState) {
        val currentState = salableFoods.value
        if (currentState is DataState.Success) {
            val updatedFoods = currentState.data.toMutableList()
            val foodToUpdate = updatedFoods[index]
            updatedFoods[index] = foodToUpdate.copy(btnState = newBtnState)
            salableFoods.postValue(DataState.Success(updatedFoods))
        }
    }

    private fun fetchData() {

    }

    suspend fun getAccessToken(): String {
        val preferences = getApplication<Application>().dataStore.data.first()
        return preferences[ACCESS_TOKEN_KEY] ?: ""
    }

    fun goToNextDay() {
        selectedDate.value = selectedDate.value?.addDay()
    }

    fun goToPreviousDay() {
        selectedDate.value = selectedDate.value?.subDay()
    }

}