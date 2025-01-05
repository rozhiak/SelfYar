package com.rmblack.selfyar.recyclerviews.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.rmblack.selfyar.R
import com.rmblack.selfyar.databinding.ItemFoodBinding
import com.rmblack.selfyar.network.models.response.FoodOnBuy
import com.rmblack.selfyar.network.models.response.convertToFood
import com.rmblack.selfyar.recyclerviews.diffutils.OnBuyFoodDiffUtil
import com.rmblack.selfyar.utils.Utilities
import com.rmblack.selfyar.utils.changeIconColor

class OnBuyFoodVH(
    private val binding: ItemFoodBinding,
    private val clickCallback: OnBuyFoodClicksCallback
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(food: FoodOnBuy) {
        binding.food = food.convertToFood()
        binding.rootCard.setOnClickListener {
            clickCallback.onOnBuyFoodClicked(food)
        }
        val optionButton = binding.btnOptions
        optionButton.setOnClickListener {
            clickCallback.onOptionsBtnCLicked(food, optionButton)
        }

        val optionsIvResID =
            if (food.bought) R.drawable.ic_barcode
            else R.drawable.ic_cancel

        val optionsColorID =
            if (food.bought) com.google.android.material.R.attr.colorOnSecondary
            else com.google.android.material.R.attr.colorError

        val optionsColor = Utilities.getThemeColor(optionsColorID, optionButton.context)

        optionButton.changeIconColor(optionsColor)
        optionButton.setImageResource(optionsIvResID)
    }
}

class OnBuyAdapter(private val onBuyFoodClickCallback: OnBuyFoodClicksCallback) :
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

interface OnBuyFoodClicksCallback {
    fun onOnBuyFoodClicked(food: FoodOnBuy)
    fun onOptionsBtnCLicked(food: FoodOnBuy, view: View)
}