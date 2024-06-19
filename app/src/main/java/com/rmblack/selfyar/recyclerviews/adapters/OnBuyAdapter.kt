package com.rmblack.selfyar.recyclerviews.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.rmblack.selfyar.databinding.ItemFoodBinding
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.recyclerviews.diffutils.FoodDiffCallBack

class OnBuyFoodVH(
    private val binding: ItemFoodBinding,
    private val clickCallback: OnBuyFoodClickCallback
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(food: Food) {
        binding.food = food
        binding.rootCard.setOnClickListener {
            clickCallback.onOnSaleFoodClicked(food)
        }
    }
}

class OnBuyAdapter(private val onBuyFoodClickCallback: OnBuyFoodClickCallback) :
    ListAdapter<Food, OnBuyFoodVH>(FoodDiffCallBack()) {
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
    fun onOnSaleFoodClicked(food: Food)
}