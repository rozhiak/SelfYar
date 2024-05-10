package com.rmblack.selfyar.bindingadapters

import androidx.databinding.BindingAdapter
import com.google.android.material.imageview.ShapeableImageView
import com.rmblack.selfyar.R
import com.rmblack.selfyar.models.Meal

object BindingAdapters {

    @BindingAdapter("meal_icon")
    @JvmStatic
    fun ShapeableImageView.setMealIcon(meal: Meal) {
        val drawableRes = when (meal) {
            Meal.LAUNCH -> R.drawable.ic_sun
            Meal.DINNER -> R.drawable.ic_moon
         }
        this.setImageResource(drawableRes)
    }

}