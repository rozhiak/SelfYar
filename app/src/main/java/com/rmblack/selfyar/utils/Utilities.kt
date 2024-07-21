package com.rmblack.selfyar.utils

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Color
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import androidx.annotation.ColorInt
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.snackbar.Snackbar.SnackbarLayout
import com.rmblack.selfyar.databinding.SnackBinding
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

object SnackBarUtil {

    const val TEST_MSG = "پیام تست است"

    private var currentSnackMsg: String? = null

    @SuppressLint("RestrictedApi")
    fun showSnackBar(
        parent: View,
        message: String,
        icon: Int,
        inflater: LayoutInflater,
    ) {
        if (currentSnackMsg == message) return
        currentSnackMsg = message

        val snackBinding = SnackBinding.inflate(inflater)
        snackBinding.data = SnackData(icon, message)

        val snack = Snackbar.make(parent, "", Snackbar.LENGTH_LONG)
        with(snack) {
            view.setBackgroundColor(Color.TRANSPARENT)
            (view as SnackbarLayout).apply {
                setPadding(0, 0, 0, 0)
                addView(snackBinding.root, 0)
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
}