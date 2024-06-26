package com.rmblack.selfyar.recyclerviews.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.rmblack.selfyar.databinding.ItemExchangeableFoodBinding
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.recyclerviews.diffutils.FoodDiffCallBack

class ExchangeFoodVH(private val binding: ItemExchangeableFoodBinding) :
    RecyclerView.ViewHolder(binding.root) {

        fun bind(food: Food) {
            binding.food = food
        }

}

class ExchangeFoodAdapter : ListAdapter<Food, ExchangeFoodVH>(FoodDiffCallBack()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExchangeFoodVH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemExchangeableFoodBinding.inflate(inflater, parent, false)
        return ExchangeFoodVH(binding)
    }

    override fun onBindViewHolder(holder: ExchangeFoodVH, position: Int) {
        holder.bind(getItem(position))
    }
}