package com.rmblack.selfyar.fragments

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSnapHelper
import androidx.recyclerview.widget.RecyclerView.HORIZONTAL
import com.rmblack.selfyar.R
import com.rmblack.selfyar.recyclerviews.adapters.SaleAdapter
import com.rmblack.selfyar.recyclerviews.adapters.SaleBtnClickCallBack
import com.rmblack.selfyar.databinding.FragmentSaleBinding
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.viewmodels.SaleViewModel
import com.rmblack.selfyar.viewmodels.data.DataState

class SaleFragment : Fragment(), SaleBtnClickCallBack {

    private val viewModel: SaleViewModel by viewModels()

    private var _binding: FragmentSaleBinding? = null

    private val binding: FragmentSaleBinding
        get() = checkNotNull(_binding) {
            "Binding is null, is view visible?"
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DataBindingUtil.inflate(
            layoutInflater,
            R.layout.fragment_sale,
            container,
            false
        )
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.vm = viewModel
        binding.lifecycleOwner = this
        setUpRefreshLayout()
        setUpSalableFoodRec()
        observeSelectedDayContent()
    }

    private fun setUpRefreshLayout() {
        binding.refreshLayout.setColorSchemeResources(R.color.winter_wizard)
        binding.refreshLayout.setProgressBackgroundColorSchemeResource(R.color.green)
    }

    private fun setUpSalableFoodRec() {
        binding.rvSalableFoods.layoutManager =
            LinearLayoutManager(requireContext(), HORIZONTAL, false)
        val saleAdapter = SaleAdapter(this)
        binding.rvSalableFoods.adapter = saleAdapter
        LinearSnapHelper().attachToRecyclerView(binding.rvSalableFoods)

        viewModel.salableFoods.observe(viewLifecycleOwner) { dataState ->
            when (dataState) {
                is DataState.Success -> {
                    saleAdapter.submitList(dataState.data)
                }

                is DataState.Loading -> {
                    // TODO show shimmer
                }
            }
        }
    }

    private fun observeSelectedDayContent() {
        viewModel.selectedDayContents.observe(viewLifecycleOwner) { dataState ->
            when (dataState) {
                is DataState.Success -> {
                    viewModel.salableFoods.value = DataState.Success(dataState.data.salableFoods)
                    viewModel.foodsOnSale.value = DataState.Success(dataState.data.foodsOnSale)
                }

                is DataState.Loading -> {
                    viewModel.salableFoods.value = DataState.Loading()
                    viewModel.foodsOnSale.value = DataState.Loading()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onClick(food: Food) {
        Log.e("sale call back", food.name)
    }

}