package com.rmblack.selfyar.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.rmblack.selfyar.R
import com.rmblack.selfyar.recyclerviews.adapters.SaleAdapter
import com.rmblack.selfyar.recyclerviews.adapters.SaleBtnClickCallBack
import com.rmblack.selfyar.databinding.FragmentSaleBinding
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.recyclerviews.adapters.OnSaleAdapter
import com.rmblack.selfyar.recyclerviews.adapters.OnSaleFoodClickCallback
import com.rmblack.selfyar.recyclerviews.layoutmanagers.ProminentLayoutManager
import com.rmblack.selfyar.viewmodels.SaleViewModel
import com.rmblack.selfyar.viewmodels.data.DataState

class SaleFragment : Fragment(), SaleBtnClickCallBack, OnSaleFoodClickCallback {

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
        binding.lifecycleOwner = viewLifecycleOwner
        setUpRefreshLayout()
        setUpSalableFoodRec()
        setUpFoodsOnSaleRec()
        observeSelectedDayContent()
    }

    private fun setUpRefreshLayout() {
        binding.refreshLayout.setColorSchemeResources(R.color.winter_wizard)
        binding.refreshLayout.setProgressBackgroundColorSchemeResource(R.color.green)
    }

    private fun setUpSalableFoodRec() {
        binding.rvSalableFoods.layoutManager =
            ProminentLayoutManager(requireContext(), 1f, 0.15f)
        val saleAdapter = SaleAdapter(this)
        binding.rvSalableFoods.adapter = saleAdapter
        LinearSnapHelper().attachToRecyclerView(binding.rvSalableFoods)

        viewModel.salableFoods.observe(viewLifecycleOwner) { dataState ->
            when (dataState) {
                is DataState.Success -> {
                    binding.rvSalableFoodsShimmer.stopShimmer()
                    binding.rvSalableFoodsShimmer.visibility = View.GONE
                    binding.rvSalableFoods.visibility = View.VISIBLE
                    saleAdapter.submitList(dataState.data)
                }

                is DataState.Loading -> {
                    binding.rvSalableFoods.visibility = View.GONE
                    binding.rvSalableFoodsShimmer.visibility = View.VISIBLE
                    binding.rvSalableFoodsShimmer.startShimmer()
                }
            }
        }

        disableRefreshOnScrolling()
    }

    private fun disableRefreshOnScrolling() {
        binding.rvSalableFoods.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
                // State 1 is when recycler view is scrolling.
                binding.refreshLayout.isEnabled = newState != 1
            }
        })
    }

    private fun setUpFoodsOnSaleRec() {
        binding.rvFoodsOnSale.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        val onSaleAdapter = OnSaleAdapter(this)
        binding.rvFoodsOnSale.adapter = onSaleAdapter

        viewModel.foodsOnSale.observe(viewLifecycleOwner) { dataState ->
            when (dataState) {
                is DataState.Success -> {
                    binding.rvFoodsOnSaleShimmer.stopShimmer()
                    binding.rvFoodsOnSaleShimmer.visibility = View.GONE
                    binding.rvFoodsOnSale.visibility = View.VISIBLE
                    onSaleAdapter.submitList(dataState.data)
                }

                is DataState.Loading -> {
                    binding.rvFoodsOnSale.visibility = View.GONE
                    binding.rvFoodsOnSaleShimmer.visibility = View.VISIBLE
                    binding.rvFoodsOnSaleShimmer.startShimmer()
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

    override fun onSaleBtnClicked(food: Food) {
        // TODO("Not yet implemented")
    }

    override fun onOnSaleFoodClicked(food: Food) {
        // TODO("Not yet implemented")
    }

}