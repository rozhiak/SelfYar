package com.rmblack.selfyar.fragments

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import com.github.razir.progressbutton.bindProgressButton
import com.rmblack.selfyar.R
import com.rmblack.selfyar.databinding.FragmentBuyBinding
import com.rmblack.selfyar.viewmodels.BuyViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class BuyFragment : Fragment() {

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
        binding.lifecycleOwner = this
        setUpRefreshLayout()
        bindProgressButton(binding.btnBuy)
    }

    private fun setUpRefreshLayout() {
        binding.refreshLayout.setColorSchemeResources(R.color.winter_wizard)
        binding.refreshLayout.setProgressBackgroundColorSchemeResource(R.color.green)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}