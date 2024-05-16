package com.rmblack.selfyar.recyclerviews.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.rmblack.selfyar.databinding.ItemSaleFoodBinding
import com.rmblack.selfyar.models.Food

class SaleFoodViewHolder(
    private val binding: ItemSaleFoodBinding,
    private val saleBtnClickCallBack: SaleBtnClickCallBack
) :
    RecyclerView.ViewHolder(binding.root) {
    fun bind(food: Food) {
        binding.food = food
        binding.btnSale.setOnClickListener {
            saleBtnClickCallBack.onClick(food)
        }
    }
}

class SaleAdapter(
    private val saleBtnClickCallBack: SaleBtnClickCallBack
) :
    ListAdapter<Food, SaleFoodViewHolder>(FoodDiffCallBack()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SaleFoodViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemSaleFoodBinding.inflate(inflater, parent, false)
        return SaleFoodViewHolder(binding, saleBtnClickCallBack)
    }

    override fun onBindViewHolder(holder: SaleFoodViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}

private class FoodDiffCallBack : DiffUtil.ItemCallback<Food>() {
    override fun areItemsTheSame(oldItem: Food, newItem: Food): Boolean {
        return oldItem == newItem
    }

    override fun areContentsTheSame(oldItem: Food, newItem: Food): Boolean {
        return oldItem == newItem
    }
}

interface SaleBtnClickCallBack {
    fun onClick(food: Food)
}