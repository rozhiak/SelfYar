package com.rmblack.selfyar.utils

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Color
import android.util.TypedValue
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import androidx.annotation.ColorInt
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.snackbar.Snackbar.SnackbarLayout
import com.rmblack.selfyar.R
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

    private const val SIDE_MARGIN = 30

    private const val TEST_MSG = "پیام تست است"

    sealed class SnackType(val msg: String, val icon: Int) {
        class TEST : SnackType(TEST_MSG, R.drawable.ic_university)
    }

    private var currentSnackMsg: String? = null

    @SuppressLint("RestrictedApi")
    fun showSnackBar(
        parent: View,
        inflater: LayoutInflater,
        snackType: SnackType
    ) {
        val (message: String, icon: Int) = Pair(snackType.msg, snackType.icon)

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
        params.gravity = Gravity.TOP
        layoutParams = params
    }
}