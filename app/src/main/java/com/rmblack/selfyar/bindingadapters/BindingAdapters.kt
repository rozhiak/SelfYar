package com.rmblack.selfyar.bindingadapters

import android.widget.ArrayAdapter
import androidx.appcompat.widget.AppCompatSpinner
import androidx.databinding.BindingAdapter
import androidx.lifecycle.MutableLiveData
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.google.android.material.imageview.ShapeableImageView
import com.google.android.material.textview.MaterialTextView
import com.rmblack.selfyar.R
import com.rmblack.selfyar.models.FoodStatus
import com.rmblack.selfyar.models.Meal
import com.rmblack.selfyar.viewmodels.data.SpinnerDataState

object BindingAdapters {

    @BindingAdapter("meal")
    @JvmStatic
    fun ShapeableImageView.setMealIcon(meal: Meal) {
        val drawableRes = when (meal) {
            Meal.LAUNCH -> R.drawable.ic_sun
            Meal.DINNER -> R.drawable.ic_moon
        }
        setImageResource(drawableRes)
    }

    @BindingAdapter("food_status")
    @JvmStatic
    fun MaterialTextView.setMealStatus(status: FoodStatus) {
        val statusString = when (status) {
            FoodStatus.FINDING_BUYER -> "جستجوی\nخریدار"
            FoodStatus.LOADING -> "در حال\nانجام"
            FoodStatus.READY_TO_SALE -> "آماده\nفروش"
            FoodStatus.SOLED -> "فروخته\nشد"
        }
        text = statusString
    }

    @BindingAdapter("is_refreshing")
    @JvmStatic
    fun SwipeRefreshLayout.setRefreshingState(isRefreshing: Boolean) {
        this.isRefreshing = isRefreshing
    }

}

object SpinnerBindingAdapters {

    @BindingAdapter("data")
    @JvmStatic
    fun AppCompatSpinner.setEntries(dataState: MutableLiveData<SpinnerDataState<List<String>>>) {
        dataState.value?.let {
            when(it) {
                is SpinnerDataState.Success -> {
                    isEnabled = true
                    val adapter =
                        ArrayAdapter(
                            context,
                            android.R.layout.simple_spinner_item,
                            it.data
                        )
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                    this.adapter = adapter
                }

                is SpinnerDataState.NotDefined -> {
                    isEnabled = false
                }

                is SpinnerDataState.Loading -> {}
            }
        }
    }

}