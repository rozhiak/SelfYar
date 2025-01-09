package com.rmblack.selfyar.fragments

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.github.razir.progressbutton.bindProgressButton
import com.rmblack.selfyar.R
import com.rmblack.selfyar.databinding.FragmentBuyBinding
import com.rmblack.selfyar.network.models.response.FoodOnBuy
import com.rmblack.selfyar.recyclerviews.adapters.OnBuyAdapter
import com.rmblack.selfyar.recyclerviews.adapters.OnBuyFoodClicksCallback
import com.rmblack.selfyar.utils.PersianNum
import com.rmblack.selfyar.utils.SnackBarUtil
import com.rmblack.selfyar.utils.Utilities
import com.rmblack.selfyar.viewmodels.BuyViewModel
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class BuyFragment : Fragment(), OnBuyFoodClicksCallback {

    private val viewModel: BuyViewModel by viewModels()

    private var _binding: FragmentBuyBinding? = null

    private val binding: FragmentBuyBinding
        get() = checkNotNull(_binding) {
            "Binding is null, is view visible?"
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DataBindingUtil.inflate(
            layoutInflater,
            R.layout.fragment_buy,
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
        setUpFoodsOnBuyRec()
        setUpRightBtn()
        setUpLeftBtn()
        setUpBuyBtn()
        setUpDateHeaderClick()
        observeSelectedDate()
        observeSelectedMealPos()
        observeSelectedSelfPos()
        observeErrorMsg()
    }

    private fun observeSelectedSelfPos() {
        viewModel.selectedSelfPos.observe(viewLifecycleOwner) {
            viewModel.fetchFoods()
        }
    }

    private fun observeSelectedMealPos() {
        viewModel.selectedMealPos.observe(viewLifecycleOwner) {
            viewModel.fetchFoods()
        }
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
            viewModel.fetchBuyScreenData()
            viewLifecycleOwner.lifecycleScope.launch {
                delay(800)
                binding.refreshLayout.isRefreshing = false
            }
        }
    }

    private fun setUpFoodsOnBuyRec() {
        binding.rvFoodsOnBuy.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        val onBuyAdapter = OnBuyAdapter(this)
        binding.rvFoodsOnBuy.adapter = onBuyAdapter

        viewModel.foodsOnBuy.observe(viewLifecycleOwner) { dataState ->
            when (dataState) {
                is DataState.Success -> {
                    binding.rvFoodsOnBuy.visibility = View.VISIBLE
                    binding.foodsOnBuyShimmer.visibility = View.GONE
                    onBuyAdapter.submitList(dataState.data)
                    if (dataState.data.isEmpty())
                        shouldShowEmpty(true)
                    else
                        shouldShowEmpty(false)
                }

                is DataState.Loading -> {
                    onBuyAdapter.submitList(emptyList())
                    onBuyAdapter.notifyDataSetChanged()
                    binding.rvFoodsOnBuy.visibility = View.GONE
                    binding.foodsOnBuyShimmer.visibility = View.VISIBLE
                    shouldShowEmpty(false)
                }

                is DataState.NotDefined -> {}
            }
        }
    }

    private fun shouldShowEmpty(showEmpty: Boolean) {
        if (showEmpty) {
            binding.ivEmpty.visibility = View.VISIBLE
            binding.tvEmpty.visibility = View.VISIBLE
        } else {
            binding.ivEmpty.visibility = View.INVISIBLE
            binding.tvEmpty.visibility = View.INVISIBLE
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

    private fun setUpBuyBtn() {
        bindProgressButton(binding.btnBuy)

        binding.btnBuy.setOnClickListener {
            viewModel.buy()
        }
    }

    private fun observeSelectedDate() {
        viewModel.selectedDate.observe(viewLifecycleOwner) {
            viewModel.day.value = it.dayName()
            viewModel.month.value = it.monthName()
            viewModel.dayOfMonth.value = PersianNum.convert(it.shDay.toString())
            viewModel.fetchFoods()
            viewModel.fetchFoodsOnBuy()
        }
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

    override fun onOnBuyFoodClicked(food: FoodOnBuy) {
        // TODO("Not yet implemented")
    }

    override fun onOptionsBtnCLicked(food: FoodOnBuy, view: View) {
        if (food.bought) {
            SnackBarUtil.showSnackBar(
                binding.root,
                layoutInflater,
                SnackBarUtil.SnackData(getString(R.string.forgetfulness_code, food.code), R.drawable.ic_barcode)
            )
        } else {
            viewModel.deleteBuyItem(food.id.toString())
        }
    }

}