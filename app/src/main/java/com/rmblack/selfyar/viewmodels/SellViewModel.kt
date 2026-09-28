package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.network.models.ApiCallResult
import com.rmblack.selfyar.network.models.response.OnSellFood
import com.rmblack.selfyar.network.models.response.ReservedFood
import com.rmblack.selfyar.repository.Repository
import com.rmblack.selfyar.utils.PreferencesKeys.ACCESS_TOKEN_KEY
import com.rmblack.selfyar.utils.dataStore
import com.rmblack.selfyar.viewmodels.data.ButtonState
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import saman.zamani.persiandate.PersianDate
import javax.inject.Inject

@HiltViewModel
class SellViewModel @Inject constructor(
    application: Application,
    private val repository: Repository
) : AndroidViewModel(application) {

    enum class SaleButtonText(val text: String) {
        SALE("فروش"),
        LOADING("کمی صبر... ")
    }

    val selectedDate = MutableLiveData(PersianDate(System.currentTimeMillis()))

    val dayOfMonth = MutableLiveData<String>()

    val month = MutableLiveData<String>()

    val day = MutableLiveData<String>()

    val salableFoods = MutableLiveData<DataState<List<ReservedFood>>>(DataState.Loading())

    val foodsOnSale = MutableLiveData<DataState<List<OnSellFood>>>(DataState.Loading())

    // Error Msg
    private val _errorMsg = MutableSharedFlow<String?>()
    val errorMsg = _errorMsg.asSharedFlow()

    private fun updateFoodButtonState(index: Int, newBtnState: ButtonState) {
        val currentState = salableFoods.value
        if (currentState is DataState.Success) {
            val updatedFoods = currentState.data.toMutableList()
            val foodToUpdate = updatedFoods[index]
            updatedFoods[index] = foodToUpdate.copy(btnState = newBtnState)
            salableFoods.postValue(DataState.Success(updatedFoods))
        }
    }

    fun fetchData() {
        getReservedFoods()
        getOnSellFoods()
    }

    suspend fun getAccessToken(): String {
        val preferences = getApplication<Application>().dataStore.data.first()
        return preferences[ACCESS_TOKEN_KEY] ?: ""
    }

    fun goToNextDay() {
        selectedDate.value = selectedDate.value?.addDay()
    }

    fun goToToday() {
        selectedDate.value = PersianDate(System.currentTimeMillis())
    }

    fun goToPreviousDay() {
        selectedDate.value = selectedDate.value?.subDay()
    }

    private fun triggerErrorMsg(errorMsg: String?) {
        viewModelScope.launch {
            _errorMsg.emit(errorMsg)
        }
    }

    fun sellFood(food: Food, index: Int, colorSecondary: Int) {
        viewModelScope.launch {
            updateFoodButtonState(
                index,
                ButtonState.Loading(SaleButtonText.LOADING.text, colorSecondary)
            )

            repository.sellFood(
                getAccessToken(),
                food.foodId,
                food.meal.code,
                food.price,
                "${selectedDate.value?.grgYear}-${selectedDate.value?.grgMonth}-${selectedDate.value?.grgDay}",
                food.selfId
            ).collect { response ->
                when (response) {
                    is ApiCallResult.Error -> {
                        if (response.msg == "400 ") {
                            triggerErrorMsg("این وعده را قبلا در لیست فروش قرار داده اید.")
                        } else  {
                            triggerErrorMsg("مشکلی در ارتباط با سرور پیش آمده است.")
                        }
                    }

                    is ApiCallResult.Loading -> {}
                    is ApiCallResult.Success -> {
                        updateFoodButtonState(
                            index,
                            ButtonState.Enabled(SaleButtonText.SALE.text)
                        )

                        getOnSellFoods()
                    }
                }
            }
        }
    }

    fun getReservedFoods() {

        if (selectedDate.value == null) return

        salableFoods.value = DataState.Loading()
        viewModelScope.launch {
            repository.getReservedFoods(
                getAccessToken(),
                selectedDate.value!!
            ).collect {
                when (it) {
                    is ApiCallResult.Error -> {

                    }

                    is ApiCallResult.Loading -> {}
                    is ApiCallResult.Success -> {
                        it.data?.let { reservedFoods ->
                            salableFoods.value = DataState.Success(reservedFoods)
                        }
                    }
                }
            }
        }
    }

    fun getOnSellFoods() {
        if (selectedDate == null) return

        foodsOnSale.value = DataState.Loading()

        viewModelScope.launch {
            repository.getOnSellFoods(
                getAccessToken(),
                selectedDate.value!!
            ).collect {
                when (it) {
                    is ApiCallResult.Error -> {

                    }
                    is ApiCallResult.Loading -> {}
                    is ApiCallResult.Success -> {
                        it.data?.let { onSaleFoods ->
                            foodsOnSale.value = DataState.Success(onSaleFoods)
                        }
                    }
                }
            }
        }
    }

    fun deleteSellItem(foodId: String) {
        viewModelScope.launch {
            repository.deleteSellItem(
                getAccessToken(),
                foodId
            ).collect {
                when(it) {
                    is ApiCallResult.Error -> {
                        triggerErrorMsg("مشکلی در ارتباط با سرور رخ داد.")
                    }
                    is ApiCallResult.Loading -> {}
                    is ApiCallResult.Success -> {
                        getOnSellFoods()
                    }
                }
            }
        }
    }

}