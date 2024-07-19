package com.rmblack.selfyar.recyclerviews.diffutils

import androidx.recyclerview.widget.DiffUtil
import com.rmblack.selfyar.models.Food

class FoodDiffCallBack : DiffUtil.ItemCallback<Food>() {
    override fun areItemsTheSame(oldItem: Food, newItem: Food): Boolean {
        return oldItem.name == newItem.name &&
                oldItem.meal == newItem.meal &&
                oldItem.selfName == newItem.selfName
    }

    override fun areContentsTheSame(oldItem: Food, newItem: Food): Boolean {
        return oldItem == newItem
    }
}