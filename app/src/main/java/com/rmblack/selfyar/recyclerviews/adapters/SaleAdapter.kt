package com.rmblack.selfyar.recyclerviews.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.rmblack.selfyar.databinding.ItemSaleFoodBinding
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.recyclerviews.diffutils.FoodDiffCallBack

class SaleFoodVH(
    private val binding: ItemSaleFoodBinding,
    private val saleBtnClickCallBack: SaleBtnClickCallBack
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(food: Food) {
        binding.food = food
        binding.btnSale.setOnClickListener {
            saleBtnClickCallBack.onSaleBtnClicked(food)
        }
    }
}

class SaleAdapter(
    private val saleBtnClickCallBack: SaleBtnClickCallBack
) : ListAdapter<Food, SaleFoodVH>(FoodDiffCallBack()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SaleFoodVH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemSaleFoodBinding.inflate(inflater, parent, false)
        return SaleFoodVH(binding, saleBtnClickCallBack)
    }

    override fun onBindViewHolder(holder: SaleFoodVH, position: Int) {
        holder.bind(getItem(position))
    }
}

interface SaleBtnClickCallBack {
    fun onSaleBtnClicked(food: Food)
}