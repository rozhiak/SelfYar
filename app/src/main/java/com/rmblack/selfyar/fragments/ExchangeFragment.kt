package com.rmblack.selfyar.fragments

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import com.rmblack.selfyar.R
import com.rmblack.selfyar.databinding.FragmentExchangeBinding
import com.rmblack.selfyar.viewmodels.ExchangeViewModel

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
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}