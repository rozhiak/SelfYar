package com.rmblack.selfyar.recyclerviews.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.rmblack.selfyar.databinding.ItemExchangeableFoodBinding
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.network.models.response.ReservedFood
import com.rmblack.selfyar.network.models.response.convertToFood
import com.rmblack.selfyar.recyclerviews.diffutils.FoodDiffCallBack

class ExchangeFoodVH(private val binding: ItemExchangeableFoodBinding) :
    RecyclerView.ViewHolder(binding.root) {

        fun bind(food: ReservedFood) {
            binding.food = food.convertToFood()
        }

}

class ExchangeFoodAdapter : ListAdapter<ReservedFood, ExchangeFoodVH>(FoodDiffCallBack()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExchangeFoodVH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemExchangeableFoodBinding.inflate(inflater, parent, false)
        return ExchangeFoodVH(binding)
    }

    override fun onBindViewHolder(holder: ExchangeFoodVH, position: Int) {
        holder.bind(getItem(position))
    }
}