package com.rmblack.selfyar.bindingadapters

import android.view.View
import android.widget.AdapterView
import androidx.appcompat.widget.AppCompatSpinner
import androidx.databinding.BindingAdapter
import androidx.databinding.InverseBindingAdapter
import androidx.databinding.InverseBindingListener
import androidx.lifecycle.MutableLiveData
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.google.android.material.imageview.ShapeableImageView
import com.google.android.material.textview.MaterialTextView
import com.rmblack.selfyar.R
import com.rmblack.selfyar.models.FoodStatus
import com.rmblack.selfyar.models.Meal
import com.rmblack.selfyar.spinner.SpinnerAdapter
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

    @BindingAdapter("data", "icon")
    @JvmStatic
    fun AppCompatSpinner.setEntries(
        data: MutableLiveData<SpinnerDataState<List<String>>>,
        icon: Int
    ) {
        data.value?.let {
            when (it) {
                is SpinnerDataState.Success -> {
                    isEnabled = true
                    setSpinnerAdapter(it, icon)
                }

                is SpinnerDataState.NotDefined -> {
                    isEnabled = false
                }

                is SpinnerDataState.Loading -> {}
            }
        }
    }

    private fun AppCompatSpinner.setSpinnerAdapter(
        it: SpinnerDataState.Success<List<String>>,
        icon: Int
    ) {
        val adapter =
            SpinnerAdapter(
                context,
                android.R.layout.simple_spinner_item,
                it.data,
                tag as String,
                icon
            )
        this.adapter = adapter
        if (it.data.isNotEmpty()) setSelectedItemPos(1) // Default selected item
    }

    @BindingAdapter("selected_item_pos")
    @JvmStatic
    fun AppCompatSpinner.setSelectedItemPos(newPosition: Int) {
        if (selectedItemPosition != newPosition) {
            setSelection(newPosition, true)
        }
    }

    @InverseBindingAdapter(attribute = "selected_item_pos", event = "selected_item_pos_changed")
    @JvmStatic
    fun AppCompatSpinner.getSelectedItemPos(): Int {
        return selectedItemPosition
    }

    @BindingAdapter("selected_item_pos_changed")
    @JvmStatic
    fun AppCompatSpinner.setSpinnerListeners(inverseBindingListener: InverseBindingListener) {
        onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
                inverseBindingListener.onChange()
            }

            override fun onNothingSelected(p0: AdapterView<*>?) {
                inverseBindingListener.onChange()
            }
        }
    }

}