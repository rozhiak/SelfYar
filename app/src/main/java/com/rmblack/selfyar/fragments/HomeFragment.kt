package com.rmblack.selfyar.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.PopupMenu
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.rmblack.selfyar.R
import com.rmblack.selfyar.databinding.FragmentHomeBinding
import com.rmblack.selfyar.viewmodels.HomeViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding

    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_home, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupSmoothBottomMenu()
    }

    private fun setupSmoothBottomMenu() {
        val popupMenu = PopupMenu(requireContext(), null)
        popupMenu.menuInflater.inflate(R.menu.home_navigation_menu, popupMenu.menu)
        val navHost = childFragmentManager.findFragmentById(R.id.home_nav_host)
        val navController = navHost?.findNavController()
        navController?.let {
            binding.homeBottomBar.setupWithNavController(popupMenu.menu, navController)
        }
    }

}