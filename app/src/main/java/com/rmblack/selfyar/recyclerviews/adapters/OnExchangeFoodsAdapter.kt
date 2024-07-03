package com.rmblack.selfyar.recyclerviews.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.rmblack.selfyar.databinding.ItemOnExchangeFoodsBinding
import com.rmblack.selfyar.models.OnExchangeFoods
import com.rmblack.selfyar.recyclerviews.diffutils.OnExchangeFoodsDiffUtil

class OnExchangeFoodsVH(
    private val binding: ItemOnExchangeFoodsBinding,
    private val onExchangeFoodsItemClickCallBack: OnExchangeFoodsItemClickCallBack
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(onExchangeFoods: OnExchangeFoods) {
        binding.oefs = onExchangeFoods
        binding.cvRoot.setOnClickListener {
            onExchangeFoodsItemClickCallBack.onClick(onExchangeFoods)
        }
    }

}

class OnExchangeFoodsAdapter(private val onExchangeFoodsItemClickCallBack: OnExchangeFoodsItemClickCallBack) :
    ListAdapter<OnExchangeFoods, OnExchangeFoodsVH>(OnExchangeFoodsDiffUtil()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnExchangeFoodsVH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemOnExchangeFoodsBinding.inflate(inflater, parent, false)
        return OnExchangeFoodsVH(binding, onExchangeFoodsItemClickCallBack)
    }

    override fun onBindViewHolder(holder: OnExchangeFoodsVH, position: Int) {
        holder.bind(getItem(position))
    }
}

interface OnExchangeFoodsItemClickCallBack {
    fun onClick(onExchangeFoods: OnExchangeFoods)
}