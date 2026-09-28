package com.rmblack.selfyar.fragments

import androidx.fragment.app.viewModels
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.github.razir.progressbutton.bindProgressButton
import com.rmblack.selfyar.R
import com.rmblack.selfyar.databinding.FragmentExchangeBinding
import com.rmblack.selfyar.models.OnExchangeFoods
import com.rmblack.selfyar.recyclerviews.adapters.ExchangeFoodAdapter
import com.rmblack.selfyar.recyclerviews.adapters.OnExchangeFoodsAdapter
import com.rmblack.selfyar.recyclerviews.adapters.OnExchangeFoodsItemClickCallBack
import com.rmblack.selfyar.recyclerviews.layoutmanagers.ProminentLayoutManager
import com.rmblack.selfyar.utils.PersianNum
import com.rmblack.selfyar.utils.SnackBarUtil
import com.rmblack.selfyar.utils.Utilities
import com.rmblack.selfyar.viewmodels.ExchangeViewModel
import com.rmblack.selfyar.viewmodels.data.ButtonState
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ExchangeFragment : Fragment(), OnExchangeFoodsItemClickCallBack {

    private val viewModel: ExchangeViewModel by viewModels()

    private var _binding: FragmentExchangeBinding? = null

    private val binding: FragmentExchangeBinding
        get() = checkNotNull(_binding) {
            "Binding is null, is view visible?"
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_exchange,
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
//        setUpExchangeableFoodsRV()
        setUpOnExchangeFoodsRec()
        setUpRightBtn()
        setUpLeftBtn()
        setUpExchangeBtn()
        observeSelectedDate()
        observeErrorMsg()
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
            // TODO fetch and refresh data.
        }
    }

//    private fun setUpExchangeableFoodsRV() {
//        binding.rvExchangableFoods.layoutManager =
//            ProminentLayoutManager(requireContext(), 1f, 0.25f)
//        val exchangeAdapter = ExchangeFoodAdapter()
//        binding.rvExchangableFoods.adapter = exchangeAdapter
//        LinearSnapHelper().attachToRecyclerView(binding.rvExchangableFoods)
//
//        viewModel.exchangeableFoods.observe(viewLifecycleOwner) { dataState ->
//            when (dataState) {
//                is DataState.Success -> {
//                    binding.rvExchangableFoods.visibility = View.VISIBLE
//                    exchangeAdapter.submitList(dataState.data)
//                    binding.exchableFoodsShimmer.stopShimmer()
//                    binding.exchableFoodsShimmer.visibility = View.GONE
//                }
//
//                is DataState.Loading -> {
//                    binding.rvExchangableFoods.visibility = View.INVISIBLE
//                    binding.exchableFoodsShimmer.visibility = View.VISIBLE
//                    binding.exchableFoodsShimmer.startShimmer()
//                }
//
//                is DataState.NotDefined -> {}
//            }
//        }
//
//        disableRefreshOnScrolling()
//    }

    private fun disableRefreshOnScrolling() {
        binding.rvExchangableFoods.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
                // State 1 is when recycler view is scrolling.
                binding.refreshLayout.isEnabled = newState != 1
            }
        })
    }

    private fun setUpOnExchangeFoodsRec() {
        binding.rvOnExchangeFoods.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        val onExchangeAdapter = OnExchangeFoodsAdapter(this)
        binding.rvOnExchangeFoods.adapter = onExchangeAdapter

        viewModel.onExchangeFoods.observe(viewLifecycleOwner) { state ->
            when (state) {
                is DataState.Success -> {
                    binding.shimmerOnExchangeFoods.visibility = View.INVISIBLE
                    binding.shimmerOnExchangeFoods.hideShimmer()
                    binding.rvOnExchangeFoods.visibility = View.VISIBLE
                    onExchangeAdapter.submitList(state.data)
                }

                is DataState.Loading -> {
                    binding.shimmerOnExchangeFoods.visibility = View.VISIBLE
                    binding.shimmerOnExchangeFoods.showShimmer(true)
                    binding.rvOnExchangeFoods.visibility = View.GONE
                }

                is DataState.NotDefined -> {}
            }
        }
    }

    private fun setUpRightBtn() {
        binding.btnRight.setOnClickListener {
            viewModel.goToNextDay()
        }
    }

    private fun setUpLeftBtn() {
        binding.btnLeft.setOnClickListener {
            viewModel.goToPreviousDay()
        }
    }

    private fun setUpExchangeBtn() {
        bindProgressButton(binding.btnExchange)

        binding.btnExchange.setOnClickListener {
            viewModel.exchangeBtnState.value =
                ButtonState.Loading(ExchangeViewModel.ExchangeButtonText.LOADING.text)

            // TODO perform exchange process.

            // Delete this code
            lifecycleScope.launch {
                delay(3000)
                viewModel.exchangeBtnState.value =
                    ButtonState.Enabled(ExchangeViewModel.ExchangeButtonText.EXCHANGE.text)
            }
            //
        }
    }

    private fun observeSelectedDate() {
        viewModel.selectedDate.observe(viewLifecycleOwner) {
            viewModel.day.value = it.dayName()
            viewModel.month.value = it.monthName()
            viewModel.dayOfMonth.value = PersianNum.convert(it.shDay.toString())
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

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

    override fun onClick(onExchangeFoods: OnExchangeFoods) {
        // For test
        Log.e(
            "ExchangeFragment",
            onExchangeFoods.firstFoodName + " " + onExchangeFoods.secondFoodName
        )
        //
    }

}