package com.rmblack.selfyar.recyclerviews.diffutils

import androidx.recyclerview.widget.DiffUtil
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.network.models.response.ReservedFood

class ResevedFoodDiffCallBack : DiffUtil.ItemCallback<ReservedFood>() {
    override fun areItemsTheSame(oldItem: ReservedFood, newItem: ReservedFood): Boolean {
        return oldItem.foodNames == newItem.foodNames &&
                oldItem.mealTypeId == newItem.mealTypeId &&
                oldItem.selfName == newItem.selfName
    }

    override fun areContentsTheSame(oldItem: ReservedFood, newItem: ReservedFood): Boolean {
        return oldItem == newItem
    }
}

class FoodDiffCallBack : DiffUtil.ItemCallback<Food>() {
    override fun areItemsTheSame(oldItem: Food, newItem: Food): Boolean {
        return oldItem.name == newItem.name &&
                oldItem.mealTypeId == newItem.mealTypeId &&
                oldItem.selfName == newItem.selfName
    }

    override fun areContentsTheSame(oldItem: Food, newItem: Food): Boolean {
        return oldItem == newItem
    }
}