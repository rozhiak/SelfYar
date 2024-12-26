package com.rmblack.selfyar.recyclerviews.diffutils

import androidx.recyclerview.widget.DiffUtil
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.network.models.response.ReservedFood

class FoodDiffCallBack : DiffUtil.ItemCallback<ReservedFood>() {
    override fun areItemsTheSame(oldItem: ReservedFood, newItem: ReservedFood): Boolean {
        return oldItem.foodNames == newItem.foodNames &&
                oldItem.mealTypeId == newItem.mealTypeId &&
                oldItem.selfName == newItem.selfName
    }

    override fun areContentsTheSame(oldItem: ReservedFood, newItem: ReservedFood): Boolean {
        return oldItem == newItem
    }
}