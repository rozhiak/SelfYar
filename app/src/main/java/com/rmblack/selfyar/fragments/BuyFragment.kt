package com.rmblack.selfyar.fragments

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.github.razir.progressbutton.bindProgressButton
import com.rmblack.selfyar.R
import com.rmblack.selfyar.databinding.FragmentBuyBinding
import com.rmblack.selfyar.models.Food
import com.rmblack.selfyar.recyclerviews.adapters.OnBuyAdapter
import com.rmblack.selfyar.recyclerviews.adapters.OnBuyFoodClickCallback
import com.rmblack.selfyar.viewmodels.BuyViewModel
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class BuyFragment : Fragment(), OnBuyFoodClickCallback {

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
        bindProgressButton(binding.btnBuy)
        setUpFoodsOnBuyRec()
        setUpRightBtn()
        setUpLeftBtn()
    }

    private fun setUpRefreshLayout() {
        binding.refreshLayout.setColorSchemeResources(R.color.refreshing_color)
        binding.refreshLayout.setProgressBackgroundColorSchemeResource(R.color.refreshing_background)
        binding.refreshLayout.setOnRefreshListener {
            // TODO fetch and refresh data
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
                }

                is DataState.Loading -> {
                    binding.rvFoodsOnBuy.visibility = View.GONE
                    binding.foodsOnBuyShimmer.visibility = View.VISIBLE
                }

                is DataState.NotDefined -> {}
            }
        }
    }

    private fun setUpRightBtn() {
        // TODO Change selected current day to next day
    }

    private fun setUpLeftBtn() {
        // TODO Change selected current day to previous day
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onOnSaleFoodClicked(food: Food) {
        // TODO("Not yet implemented")
    }

}