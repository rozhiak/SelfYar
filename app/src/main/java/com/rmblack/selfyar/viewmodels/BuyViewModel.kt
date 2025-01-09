package com.rmblack.selfyar.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.rmblack.selfyar.R
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.network.models.response.FoodOnBuy
import com.rmblack.selfyar.models.Meal
import com.rmblack.selfyar.network.models.ApiCallResult
import com.rmblack.selfyar.network.models.response.Self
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
class BuyViewModel @Inject constructor(
    application: Application,
    private val repository: Repository
) : AndroidViewModel(application) {

    enum class BuyButtonText(val text: String) {
        BUY("خرید"),
        LOADING("کمی صبر... ")
    }

    val selectedDate = MutableLiveData(PersianDate(System.currentTimeMillis()))

    val dayOfMonth = MutableLiveData<String>()

    val month = MutableLiveData<String>()

    val day = MutableLiveData<String>()

    val buyBtnState = MutableLiveData<ButtonState>(ButtonState.Enabled(BuyButtonText.BUY.text))

    val foodsOnBuy = MutableLiveData<DataState<List<FoodOnBuy>>>(DataState.Loading())

    // Self properties
    val selfNames = MutableLiveData<DataState<List<Self>>>(DataState.Loading())

    val selectedSelfPos = MutableLiveData(1)

    val selfIcon: Int = R.drawable.ic_self

    // Meal properties
    val mealNames = MutableLiveData<DataState<List<String>>>(DataState.Loading())

    val selectedMealPos = MutableLiveData(1)

    val mealIcon: Int = R.drawable.ic_sun_moon

    // Food properties
    val foodNames = MutableLiveData<DataState<List<Food>>>(DataState.Loading())

    val selectedFoodPos = MutableLiveData(1)

    val foodIcon: Int = R.drawable.ic_food

    // Error Msg
    private val _errorMsg = MutableSharedFlow<String?>()
    val errorMsg = _errorMsg.asSharedFlow()

    private fun triggerErrorMsg(errorMsg: String?) {
        viewModelScope.launch {
            _errorMsg.emit(errorMsg)
        }
    }

    init {
        viewModelScope.launch {
            fetchBuyScreenData()
            mealNames.value = DataState.Success(
                listOf(
                    "ناهار",
                    "شام"
                )
            )
        }
    }

    fun fetchBuyScreenData() {
        fetchSelfs()
        fetchFoods()
        fetchFoodsOnBuy()
    }

    private fun fetchSelfs() {
        selfNames.value = DataState.Loading()
        viewModelScope.launch {
            repository.getSelfs(getAccessToken()).collect { res ->
                when (res) {
                    is ApiCallResult.Error -> {}
                    is ApiCallResult.Loading -> {
                        selfNames.value = DataState.Loading()
                    }

                    is ApiCallResult.Success -> {
                        res.data?.let {
                            selfNames.value = DataState.Success(it)
                        }
                    }
                }
            }
        }
    }

    private suspend fun getAccessToken(): String {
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

    fun fetchFoods() {
        foodNames.value = DataState.Loading()
        if (selfNames.value !is DataState.Success) return
        if (selectedDate.value == null) return
        if (selectedMealPos.value == null) return

        viewModelScope.launch {
            repository.getFoods(
                (selfNames.value as DataState.Success).data[selectedSelfPos.value!! - 1].id,
                selectedDate.value!!,
                if (selectedMealPos.value!! == 1) Meal.LAUNCH.code else Meal.DINNER.code,
                getAccessToken()
            ).collect { state ->
                when (state) {
                    is ApiCallResult.Error -> {
                        foodNames.value = DataState.NotDefined()
                    }

                    is ApiCallResult.Loading -> {
                        foodNames.value = DataState.Loading()
                    }

                    is ApiCallResult.Success -> {
                        state.data?.let {
                            foodNames.value = DataState.Success(state.data)
                        }
                    }
                }
            }
        }
    }

    fun fetchFoodsOnBuy() {
        foodsOnBuy.value = DataState.Loading()
        viewModelScope.launch {
            repository.getFoodsOnBuy(
                getAccessToken(),
                selectedDate.value!!
            ).collect { res ->
                when (res) {
                    is ApiCallResult.Error -> {}
                    is ApiCallResult.Loading -> {
                        foodsOnBuy.value = DataState.Loading()
                    }

                    is ApiCallResult.Success -> {
                        res.data?.let {
                            foodsOnBuy.value = DataState.Success(res.data)
                        }
                    }
                }
            }
        }
    }

    fun buy() {
        if (foodNames.value !is DataState.Success) return
        if ((foodNames.value as DataState.Success<List<Food>>).data.isEmpty()) return
        if (selectedFoodPos.value == null) return

        buyBtnState.value = ButtonState.Loading(BuyButtonText.LOADING.text)

        val foodId =
            ((foodNames.value) as DataState.Success).data[selectedFoodPos.value!! - 1].foodId
        val mealTypeId = if (selectedMealPos.value == 1) Meal.LAUNCH.code else Meal.DINNER.code
        val price = ((foodNames.value) as DataState.Success).data[selectedFoodPos.value!! - 1].price
        val selfId =
            ((foodNames.value) as DataState.Success).data[selectedFoodPos.value!! - 1].selfId
        val date =
            "${selectedDate.value?.grgYear}-${selectedDate.value?.grgMonth}-${selectedDate.value?.grgDay}"


        viewModelScope.launch {
            repository.buyFood(
                getAccessToken(),
                foodId,
                mealTypeId,
                price,
                selfId,
                date
            ).collect { state ->
                when (state) {
                    is ApiCallResult.Error -> {
                        triggerErrorMsg("!مشکلی در اتصال به وجود آمده")
                        buyBtnState.value = ButtonState.Enabled(BuyButtonText.BUY.text)
                    }

                    is ApiCallResult.Loading -> {}
                    is ApiCallResult.Success -> {
                        buyBtnState.value = ButtonState.Enabled(BuyButtonText.BUY.text)
                        fetchFoodsOnBuy()
                    }
                }
            }
        }
    }

    fun deleteBuyItem(foodId: String) {
        viewModelScope.launch {
            repository.deleteBuyItem(
                getAccessToken(),
                foodId
            ).collect {
                when(it) {
                    is ApiCallResult.Error -> {
                        triggerErrorMsg("مشکلی در ارتباط با سرور رخ داد.")
                    }
                    is ApiCallResult.Loading -> {}
                    is ApiCallResult.Success -> {
                        fetchFoodsOnBuy()
                    }
                }
            }
        }
    }

}