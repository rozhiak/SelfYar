package com.rmblack.selfyar.recyclerviews.diffutils

import androidx.recyclerview.widget.DiffUtil
import com.rmblack.selfyar.models.OnExchangeFoods

class OnExchangeFoodsDiffUtil : DiffUtil.ItemCallback<OnExchangeFoods>() {
    override fun areItemsTheSame(oldItem: OnExchangeFoods, newItem: OnExchangeFoods): Boolean {
        return oldItem == newItem
    }

    override fun areContentsTheSame(oldItem: OnExchangeFoods, newItem: OnExchangeFoods): Boolean {
        return oldItem == newItem
    }
}