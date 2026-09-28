package com.rmblack.selfyar.recyclerviews.diffutils

import androidx.recyclerview.widget.DiffUtil
import com.rmblack.selfyar.network.models.response.FoodOnBuy

class OnBuyFoodDiffUtil : DiffUtil.ItemCallback<FoodOnBuy>() {
    override fun areItemsTheSame(oldItem: FoodOnBuy, newItem: FoodOnBuy): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: FoodOnBuy, newItem: FoodOnBuy): Boolean {
        return oldItem == newItem
    }
}