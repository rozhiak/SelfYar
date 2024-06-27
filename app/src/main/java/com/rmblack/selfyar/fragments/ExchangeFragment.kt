package com.rmblack.selfyar.fragments

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.github.razir.progressbutton.bindProgressButton
import com.rmblack.selfyar.R
import com.rmblack.selfyar.databinding.FragmentExchangeBinding
import com.rmblack.selfyar.recyclerviews.adapters.ExchangeFoodAdapter
import com.rmblack.selfyar.recyclerviews.layoutmanagers.ProminentLayoutManager
import com.rmblack.selfyar.viewmodels.ExchangeViewModel
import com.rmblack.selfyar.viewmodels.data.DataState

class ExchangeFragment : Fragment() {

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
        setUpExchangeableFoodsRV()
        bindProgressButton(binding.btnExchange)
    }

    private fun setUpRefreshLayout() {
        binding.refreshLayout.setColorSchemeResources(R.color.refreshing_color)
        binding.refreshLayout.setProgressBackgroundColorSchemeResource(R.color.refreshing_background)
    }

    private fun setUpExchangeableFoodsRV() {
        binding.rvExchangableFoods.layoutManager =
            ProminentLayoutManager(requireContext(), 1f, 0.25f)
        val exchangeAdapter = ExchangeFoodAdapter()
        binding.rvExchangableFoods.adapter = exchangeAdapter
        LinearSnapHelper().attachToRecyclerView(binding.rvExchangableFoods)

        viewModel.exchangeableFoods.observe(viewLifecycleOwner) { dataState ->
            when (dataState) {
                is DataState.Success -> {
                    binding.rvExchangableFoods.visibility = View.VISIBLE
                    exchangeAdapter.submitList(dataState.data)
                    binding.exchableFoodsShimmer.stopShimmer()
                    binding.exchableFoodsShimmer.visibility = View.GONE
                }

                is DataState.Loading -> {
                    binding.rvExchangableFoods.visibility = View.INVISIBLE
                    binding.exchableFoodsShimmer.visibility = View.VISIBLE
                    binding.exchableFoodsShimmer.startShimmer()
                }

                is DataState.NotDefined -> {}
            }
        }

        disableRefreshOnScrolling()
    }

    private fun disableRefreshOnScrolling() {
        binding.rvExchangableFoods.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
                // State 1 is when recycler view is scrolling.
                binding.refreshLayout.isEnabled = newState != 1
            }
        })
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}