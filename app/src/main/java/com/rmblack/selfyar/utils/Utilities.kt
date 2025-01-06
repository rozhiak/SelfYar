package com.rmblack.selfyar.utils

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.util.TypedValue
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import androidx.annotation.ColorInt
import androidx.appcompat.widget.AppCompatImageButton
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.snackbar.Snackbar.SnackbarLayout
import com.rmblack.selfyar.databinding.SnackBinding
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.models.FoodStatus
import com.rmblack.selfyar.models.Meal
import com.rmblack.selfyar.models.SnackData

class Utilities {
    companion object {
        fun getThemeColor(resId: Int, context: Context): Int {
            val typedValue = TypedValue()
            val theme = context.theme
            theme.resolveAttribute(resId, typedValue, true)
            @ColorInt val color = typedValue.data
            return color
        }
    }
}

fun AppCompatImageButton.changeIconColor(color: Int) {
    val drawable: Drawable? = this.drawable
    drawable?.mutate()?.setTint(color)
}

object SnackBarUtil {

    private const val SIDE_MARGIN = 30

    data class SnackData(val msg: String, val icon: Int)

    private var currentSnackMsg: String? = null

    @SuppressLint("RestrictedApi")
    fun showSnackBar(
        parent: View,
        inflater: LayoutInflater,
        snackData: SnackData
    ) {
        val (message: String, icon: Int) = Pair(snackData.msg, snackData.icon)

        if (currentSnackMsg == message) return
        currentSnackMsg = message

        val snackBinding = SnackBinding.inflate(inflater)
        snackBinding.data = SnackData(icon, message)

        val snack = Snackbar.make(parent, "", Snackbar.LENGTH_LONG)
        with(snack) {
            (view as SnackbarLayout).apply {
                setBackgroundColor(Color.TRANSPARENT)
                setPadding(0, 0, 0, 0)
                addView(snackBinding.root, 0)
                setTopSnackParams(SIDE_MARGIN)
            }

            addCallback(object : Snackbar.Callback() {
                override fun onDismissed(transientBottomBar: Snackbar?, event: Int) {
                    super.onDismissed(transientBottomBar, event)
                    currentSnackMsg = null
                }
            })

            show()
        }
    }

    @SuppressLint("RestrictedApi")
    private fun SnackbarLayout.setTopSnackParams(sideMargin: Int) {
        val params = layoutParams as FrameLayout.LayoutParams
        params.setMargins(
            params.leftMargin + sideMargin,
            params.topMargin,
            params.rightMargin + sideMargin,
            params.bottomMargin + sideMargin
        );
        // Set gravity as top and center
        params.gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL
        layoutParams = params
    }

    fun createDummyFood(): Food {
        return Food(
            name = "آیتمی برای نمایش وجود ندارد",
            selfName = "",
            meal = Meal.LAUNCH,
            status = FoodStatus.READY_TO_SALE,
            null,
            false,
            "",
            false,
            0,
            forExchange = false,
            sold = false,
            forSale = false,
            forSaleOnSamad = false,
            mealTypeId = 0,
            price = 0,
            reserved = false,
            selfId = 0,
            soldOnSamad = false
        )
    }

}