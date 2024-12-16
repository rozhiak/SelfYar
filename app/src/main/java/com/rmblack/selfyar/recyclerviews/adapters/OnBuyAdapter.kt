package com.rmblack.selfyar.recyclerviews.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.rmblack.selfyar.databinding.ItemFoodBinding
import com.rmblack.selfyar.models.FoodOnBuy
import com.rmblack.selfyar.models.convertToFood
import com.rmblack.selfyar.recyclerviews.diffutils.OnBuyFoodDiffUtil

class OnBuyFoodVH(
    private val binding: ItemFoodBinding,
    private val clickCallback: OnBuyFoodClickCallback
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(food: FoodOnBuy) {
        binding.food = food.convertToFood()
        binding.rootCard.setOnClickListener {
            clickCallback.onOnSaleFoodClicked(food)
        }
    }
}

class OnBuyAdapter(private val onBuyFoodClickCallback: OnBuyFoodClickCallback) :
    ListAdapter<FoodOnBuy, OnBuyFoodVH>(OnBuyFoodDiffUtil()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnBuyFoodVH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemFoodBinding.inflate(inflater, parent, false)
        return OnBuyFoodVH(binding, onBuyFoodClickCallback)
    }

    override fun onBindViewHolder(holder: OnBuyFoodVH, position: Int) {
        holder.bind(getItem(position))
    }
}

interface OnBuyFoodClickCallback {
    fun onOnSaleFoodClicked(food: FoodOnBuy)
}