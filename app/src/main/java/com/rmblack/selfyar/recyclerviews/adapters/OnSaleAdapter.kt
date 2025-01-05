package com.rmblack.selfyar.recyclerviews.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.rmblack.selfyar.R
import com.rmblack.selfyar.databinding.ItemFoodBinding
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.recyclerviews.diffutils.FoodDiffCallBack
import com.rmblack.selfyar.utils.Utilities
import com.rmblack.selfyar.utils.changeIconColor

class OnSaleFoodVH(
    private val binding: ItemFoodBinding,
    private val clickCallback: OnSaleFoodClicksCallback
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(food: Food) {
        binding.food = food
        binding.rootCard.setOnClickListener {
            clickCallback.onOnSaleFoodClicked(food)
        }
        val optionsButton = binding.btnOptions
        binding.btnOptions.setOnClickListener {
            clickCallback.onOptionsBtnClicked(food, optionsButton)
        }

        if (!food.sold) {
            optionsButton.visibility = View.GONE
        } else {
            optionsButton.setImageResource(R.drawable.ic_cancel)
            val redColorID = com.google.android.material.R.attr.colorError
            val optionsColor = Utilities.getThemeColor(redColorID, optionsButton.context)
            optionsButton.changeIconColor(optionsColor)
            optionsButton.visibility = View.VISIBLE
        }
    }
}

class OnSaleAdapter(
    private val onSaleFoodClickCallback: OnSaleFoodClicksCallback
) : ListAdapter<Food, OnSaleFoodVH>(FoodDiffCallBack()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnSaleFoodVH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemFoodBinding.inflate(inflater, parent, false)
        return OnSaleFoodVH(binding, onSaleFoodClickCallback)
    }

    override fun onBindViewHolder(holder: OnSaleFoodVH, position: Int) {
        holder.bind(getItem(position))
    }
}

interface OnSaleFoodClicksCallback {
    fun onOnSaleFoodClicked(food: Food)
    fun onOptionsBtnClicked(food: Food, view: View)
}