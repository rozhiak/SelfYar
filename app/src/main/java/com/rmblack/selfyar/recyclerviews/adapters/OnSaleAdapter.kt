package com.rmblack.selfyar.recyclerviews.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.rmblack.selfyar.databinding.ItemFoodOnSaleBinding
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.recyclerviews.diffutils.FoodDiffCallBack

class OnSaleFoodVH(
    private val binding: ItemFoodOnSaleBinding,
    private val clickCallback: OnSaleFoodClickCallback
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(food: Food) {
        binding.food = food
        binding.rootCard.setOnClickListener {
            clickCallback.onOnSaleFoodClicked(food)
        }
    }
}

class OnSaleAdapter(
    private val onSaleFoodClickCallback: OnSaleFoodClickCallback
) : ListAdapter<Food, OnSaleFoodVH>(FoodDiffCallBack()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnSaleFoodVH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemFoodOnSaleBinding.inflate(inflater, parent, false)
        return OnSaleFoodVH(binding, onSaleFoodClickCallback)
    }

    override fun onBindViewHolder(holder: OnSaleFoodVH, position: Int) {
        holder.bind(getItem(position))
    }
}

interface OnSaleFoodClickCallback {
    fun onOnSaleFoodClicked(food: Food)
}