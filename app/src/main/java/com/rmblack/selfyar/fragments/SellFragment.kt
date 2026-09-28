package com.rmblack.selfyar.fragments

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.rmblack.selfyar.R
import com.rmblack.selfyar.recyclerviews.adapters.SellAdapter
import com.rmblack.selfyar.recyclerviews.adapters.SaleBtnClickCallBack
import com.rmblack.selfyar.databinding.FragmentSaleBinding
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.network.models.response.convertToFood
import com.rmblack.selfyar.recyclerviews.adapters.OnSaleAdapter
import com.rmblack.selfyar.recyclerviews.adapters.OnSaleFoodClicksCallback
import com.rmblack.selfyar.recyclerviews.layoutmanagers.ProminentLayoutManager
import com.rmblack.selfyar.utils.PersianNum
import com.rmblack.selfyar.utils.SnackBarUtil
import com.rmblack.selfyar.utils.Utilities
import com.rmblack.selfyar.viewmodels.SellViewModel
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.properties.Delegates

@AndroidEntryPoint
class SellFragment : Fragment(), SaleBtnClickCallBack, OnSaleFoodClicksCallback {

    private var colorSecondary by Delegates.notNull<Int>()

    private val viewModel: SellViewModel by viewModels()

    private var _binding: FragmentSaleBinding? = null

    private val binding: FragmentSaleBinding
        get() = checkNotNull(_binding) {
            "Binding is null, is view visible?"
        }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        colorSecondary = Utilities.getThemeColor(
            com.google.android.material.R.attr.colorSecondary,
            context
        )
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
        setUpRightBtn()
        setUpLeftBtn()
        setUpDateHeaderClick()
        observeSelectedDate()
        observeErrorMsg()
        viewModel.fetchData()
    }

    private fun setUpRefreshLayout() {
        val colorOnPrimary = Utilities.getThemeColor(
            com.google.android.material.R.attr.colorOnPrimary,
            requireContext()
        )
        binding.refreshLayout.setColorSchemeColors(colorOnPrimary)
        val colorPrimary = Utilities.getThemeColor(
            com.google.android.material.R.attr.colorPrimary,
            requireContext()
        )
        binding.refreshLayout.setProgressBackgroundColorSchemeColor(colorPrimary)
        binding.refreshLayout.setOnRefreshListener {
            viewModel.fetchData()
            viewLifecycleOwner.lifecycleScope.launch {
                delay(800)
                binding.refreshLayout.isRefreshing = false
            }
        }
    }

    private fun setUpSalableFoodRec() {
        binding.rvSalableFoods.layoutManager =
            ProminentLayoutManager(requireContext(), 1f, 0.15f)
        val saleAdapter = SellAdapter(this, viewLifecycleOwner)
        binding.rvSalableFoods.adapter = saleAdapter
        LinearSnapHelper().attachToRecyclerView(binding.rvSalableFoods)

        viewModel.salableFoods.observe(viewLifecycleOwner) { dataState ->
            when (dataState) {
                is DataState.Success -> {
                    binding.rvSalableFoodsShimmer.stopShimmer()
                    binding.rvSalableFoodsShimmer.visibility = View.INVISIBLE
                    binding.rvSalableFoods.visibility = View.VISIBLE
                    saleAdapter.submitList(dataState.data)
                    if (dataState.data.isEmpty()) {
                        binding.cvNoReservedFood.visibility = View.VISIBLE
                    } else {
                        binding.cvNoReservedFood.visibility = View.INVISIBLE
                    }
                }

                is DataState.Loading -> {
                    binding.cvNoReservedFood.visibility = View.INVISIBLE
                    binding.rvSalableFoods.visibility = View.INVISIBLE
                    binding.rvSalableFoodsShimmer.visibility = View.VISIBLE
                    binding.rvSalableFoodsShimmer.startShimmer()
                }

                is DataState.NotDefined -> {}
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
                    binding.rvFoodsOnSaleShimmer.visibility = View.INVISIBLE
                    binding.rvFoodsOnSale.visibility = View.VISIBLE
                    onSaleAdapter.submitList(dataState.data.map { it.convertToFood() })
                    if (dataState.data.isEmpty()) {
                        binding.ivEmpty.visibility = View.VISIBLE
                        binding.tvEmpty.visibility = View.VISIBLE
                    } else {
                        binding.ivEmpty.visibility = View.INVISIBLE
                        binding.tvEmpty.visibility = View.INVISIBLE
                    }
                }

                is DataState.Loading -> {
                    binding.ivEmpty.visibility = View.INVISIBLE
                    binding.tvEmpty.visibility = View.INVISIBLE
                    binding.rvFoodsOnSale.visibility = View.INVISIBLE
                    binding.rvFoodsOnSaleShimmer.visibility = View.VISIBLE
                    binding.rvFoodsOnSaleShimmer.startShimmer()
                }

                is DataState.NotDefined -> {}
            }
        }
    }

    private fun setUpRightBtn() {
        binding.btnRight.setOnClickListener {
            viewModel.goToPreviousDay()
        }
    }

    private fun setUpLeftBtn() {
        binding.btnLeft.setOnClickListener {
            viewModel.goToNextDay()
        }
    }

    private fun setUpDateHeaderClick() {
        binding.dateHeaderContainer.setOnClickListener {
            viewModel.goToToday()
        }
    }

    private fun observeSelectedDate() {
        viewModel.selectedDate.observe(viewLifecycleOwner) {
            viewModel.day.value = it.dayName()
            viewModel.month.value = it.monthName()
            viewModel.dayOfMonth.value = PersianNum.convert(it.shDay.toString())
            refreshReservedFood()
            refreshFoodsOnSale() }
    }

    private fun refreshReservedFood() {
        val adapter = binding.rvSalableFoods.adapter as SellAdapter
        adapter.submitList(emptyList())
        adapter.notifyDataSetChanged()
        viewModel.getReservedFoods()
    }

    private fun refreshFoodsOnSale() {
        val adapter = binding.rvFoodsOnSale.adapter as OnSaleAdapter
        adapter.submitList(emptyList())
        adapter.notifyDataSetChanged()
        viewModel.getOnSellFoods()
    }

    private fun observeErrorMsg() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.errorMsg.collect {
                    SnackBarUtil.showSnackBar(
                        binding.root,
                        layoutInflater,
                        SnackBarUtil.SnackData(it ?: "", R.drawable.ic_error)
                    )
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onSaleBtnClicked(index: Int, item: Food) {
        viewModel.sellFood(item, index, colorSecondary)
    }

    override fun onOnSaleFoodClicked(food: Food) {
        // TODO("Not yet implemented")
    }

    override fun onOptionsBtnClicked(food: Food, view: View) {
        if (!food.sold) {
            viewModel.deleteSellItem(food.foodId.toString())
        }
    }

}