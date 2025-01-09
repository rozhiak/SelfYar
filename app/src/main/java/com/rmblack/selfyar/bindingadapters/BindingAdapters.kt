package com.rmblack.selfyar.bindingadapters

import android.view.View
import android.widget.AdapterView
import androidx.appcompat.widget.AppCompatSpinner
import androidx.core.content.ContextCompat
import androidx.core.text.isDigitsOnly
import androidx.databinding.BindingAdapter
import androidx.databinding.InverseBindingAdapter
import androidx.databinding.InverseBindingListener
import androidx.lifecycle.MutableLiveData
import com.facebook.shimmer.ShimmerFrameLayout
import com.github.razir.progressbutton.hideProgress
import com.github.razir.progressbutton.showProgress
import com.google.android.material.button.MaterialButton
import com.google.android.material.imageview.ShapeableImageView
import com.google.android.material.textview.MaterialTextView
import com.rmblack.selfyar.R
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.models.OnExchangeFoodsStatus
import com.rmblack.selfyar.models.FoodStatus
import com.rmblack.selfyar.models.Meal
import com.rmblack.selfyar.network.models.response.Self
import com.rmblack.selfyar.spinner.SpinnerAdapter
import com.rmblack.selfyar.utils.PersianNum
import com.rmblack.selfyar.utils.Utilities.Companion.getThemeColor
import com.rmblack.selfyar.viewmodels.data.ButtonState
import com.rmblack.selfyar.viewmodels.data.DataState

object ShimmerFrameLayoutAdapters {

    @BindingAdapter("data_state")
    @JvmStatic
    fun <T> ShimmerFrameLayout.setDataState(state: MutableLiveData<DataState<T>>) {
        state.value?.let {
            when (it) {
                is DataState.Loading -> {
                    showShimmer(true)
                }

                is DataState.Success -> {
                    stopShimmer()
                    hideShimmer()
                }

                is DataState.NotDefined -> {}
            }
        }
    }

}

object MaterialButtonAdapters {

    @BindingAdapter("btn_state")
    @JvmStatic
    fun MaterialButton.setBtnState(state: ButtonState) {
        when (state) {
            is ButtonState.Enabled -> {
                isClickable = true
                hideProgress(
                    state.text
                )
            }

            is ButtonState.Loading -> {
                isClickable = false
                val colorOnPrimary =
                    getThemeColor(com.google.android.material.R.attr.colorOnPrimary, context)
                showProgress {
                    buttonText = state.text
                    progressColor = state.btnProgressColor ?: colorOnPrimary
                }
            }
        }
    }

}

object ShapeableIVAdapters {

    @BindingAdapter("meal")
    @JvmStatic
    fun ShapeableImageView.setMealIcon(meal: Meal) {
        val drawableRes = when (meal) {
            Meal.LAUNCH -> R.drawable.ic_sun
            Meal.DINNER -> R.drawable.ic_moon
        }
        setImageResource(drawableRes)
    }

    @BindingAdapter("srcByDrawable")
    @JvmStatic
    fun ShapeableImageView.setSrcCompatByDrawable(resource: Int) {
        setImageResource(resource)
    }

}

object MaterialTextViewAdapters {

    @BindingAdapter("food_status")
    @JvmStatic
    fun MaterialTextView.setMealStatus(status: FoodStatus) {
        val statusString = when (status) {
            FoodStatus.FINDING_BUYER -> "جستجوی\nخـریـدار"
            FoodStatus.READY_TO_SALE -> "آماده\nفروش"
            FoodStatus.SOLD -> "فروخته\nشــــد"
            FoodStatus.FINDING_SELLER -> "جستجوی\nفروشنده"
            FoodStatus.BOUGHT -> "خریده\nشـــد"
        }
        text = statusString
    }

    @BindingAdapter("exchanging_foods_status")
    @JvmStatic
    fun MaterialTextView.setExchangingFoodsStatus(status: OnExchangeFoodsStatus) {
        val statusString = when (status) {
            OnExchangeFoodsStatus.ON_EXCHANGE -> "در حال\nمبادله"
            OnExchangeFoodsStatus.EXCHANGED -> "مبادله\nشد"
        }
        text = statusString
    }

    @BindingAdapter("persian_num_state")
    @JvmStatic
    fun MaterialTextView.setPersianNum(state: DataState<String>) {
        when (state) {
            is DataState.Loading -> {
                text = ContextCompat.getString(context, R.string.loading_number)
            }

            is DataState.NotDefined -> {}
            is DataState.Success -> {
                val numInString = state.data
                text = if (numInString.isDigitsOnly()) {
                    PersianNum.convert(numInString)
                } else {
                    numInString
                }
            }
        }
    }

}

object SpinnerBindingAdapters {

    @BindingAdapter("data", "icon")
    @JvmStatic
    fun AppCompatSpinner.setEntriesAndIcon(
        dataState: DataState<List<String>>,
        icon: Int
    ) {
        when (dataState) {
            is DataState.Success -> {
                isEnabled = true
                setSpinnerAdapter(dataState.data, icon)
                setSelectedItemPos(1) // Default value
            }

            is DataState.NotDefined -> {
                isEnabled = false
            }

            is DataState.Loading -> {}
        }
    }

    @BindingAdapter("self_data", "icon")
    @JvmStatic
    fun AppCompatSpinner.setSelfEntriesAndIcon(
        dataState: DataState<List<Self>>,
        icon: Int
    ) {
        when (dataState) {
            is DataState.Success -> {
                isEnabled = true
                setSelfSpinnerAdapter(dataState.data, icon)
                setSelectedItemPos(1) // Default value
            }

            is DataState.NotDefined -> {
                isEnabled = false
            }

            is DataState.Loading -> {}
        }
    }

    @BindingAdapter("food_data", "icon")
    @JvmStatic
    fun AppCompatSpinner.setFoodsEntriesAndIcon(
        dataState: DataState<List<Food>>,
        icon: Int
    ) {
        when (dataState) {
            is DataState.Success -> {
                isEnabled = true
                setFoodsSpinnerAdapter(dataState.data, icon)
                setSelectedItemPos(1) // Default value
            }

            is DataState.NotDefined -> {
                isEnabled = false
            }

            is DataState.Loading -> {}
        }
    }

    private fun AppCompatSpinner.setFoodsSpinnerAdapter(
        data: List<Food>,
        icon: Int
    ) {
        val emptyList = listOf("موردی برای نمایش وجود ندارد")
        val namesList = data.map { it.name.substringBefore("+").trim() }
        val adapter =
            SpinnerAdapter(
                context,
                android.R.layout.simple_spinner_item,
                if (data.isEmpty()) emptyList else namesList,
                tag as String,
                icon
            )
        this.adapter = adapter
    }

    private fun AppCompatSpinner.setSpinnerAdapter(
        data: List<String>,
        icon: Int
    ) {
        val adapter =
            SpinnerAdapter(
                context,
                android.R.layout.simple_spinner_item,
                data,
                tag as String,
                icon
            )
        this.adapter = adapter
    }

    private fun AppCompatSpinner.setSelfSpinnerAdapter(
        data: List<Self>,
        icon: Int
    ) {
        val adapter =
            SpinnerAdapter(
                context,
                android.R.layout.simple_spinner_item,
                data.map { it.name.substringAfter("-").trim() },
                tag as String,
                icon
            )
        this.adapter = adapter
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