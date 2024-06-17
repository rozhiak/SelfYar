package com.rmblack.selfyar.utils

import android.content.Context
import android.util.TypedValue
import androidx.annotation.ColorInt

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