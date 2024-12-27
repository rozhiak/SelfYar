package com.rmblack.selfyar.recyclerviews.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.LifecycleOwner
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.github.razir.progressbutton.bindProgressButton
import com.rmblack.selfyar.databinding.ItemSaleFoodBinding
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.network.models.response.ReservedFood
import com.rmblack.selfyar.network.models.response.convertToFood
import com.rmblack.selfyar.recyclerviews.diffutils.ResevedFoodDiffCallBack

class SaleFoodVH(
    private val binding: ItemSaleFoodBinding,
    private val saleBtnClickCallBack: SaleBtnClickCallBack,
    private val lifecycleOwner: LifecycleOwner
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(food: ReservedFood) {
        lifecycleOwner.bindProgressButton(binding.btnSale)
        binding.food = food.convertToFood()
        binding.btnSale.setOnClickListener {
            saleBtnClickCallBack.onSaleBtnClicked(adapterPosition, food.convertToFood())
        }
    }
}

class SellAdapter(
    private val saleBtnClickCallBack: SaleBtnClickCallBack,
    private val lifecycleOwner: LifecycleOwner
) : ListAdapter<ReservedFood, SaleFoodVH>(ResevedFoodDiffCallBack()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SaleFoodVH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemSaleFoodBinding.inflate(inflater, parent, false)
        return SaleFoodVH(binding, saleBtnClickCallBack, lifecycleOwner)
    }

    override fun onBindViewHolder(holder: SaleFoodVH, position: Int) {
        holder.bind(getItem(position))
    }
}

interface SaleBtnClickCallBack {
    fun onSaleBtnClicked(index: Int, item: Food)
}