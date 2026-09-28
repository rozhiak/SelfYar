package com.rmblack.selfyar.fragments

import android.content.Intent
import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import com.rmblack.selfyar.R
import com.rmblack.selfyar.activities.LoginActivity
import com.rmblack.selfyar.databinding.FragmentProfileBinding
import com.rmblack.selfyar.viewmodels.ProfileViewModel
import com.rmblack.selfyar.viewmodels.data.DataState
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProfileFragment : Fragment() {

    private val viewModel: ProfileViewModel by viewModels()

    private var _binding: FragmentProfileBinding? = null

    private val binding
        get() = checkNotNull(_binding) {
            "binding is null, is view visible?"
        }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_profile,
            container,
            false
        )
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.vm = viewModel
        binding.lifecycleOwner = viewLifecycleOwner
        handleSecondPasswordClick()
        viewModel.fetchProfileInfo()
        handleLogout()
    }

    private fun handleSecondPasswordClick() {
        binding.tvSecondPass.setOnClickListener {
            if (viewModel.samadSecondPassState.value !is DataState.Success) return@setOnClickListener

            val hiddenPassTxt = getString(R.string.hidden_password)
            if (
                (viewModel.samadSecondPassState.value as DataState.Success<String>).data == hiddenPassTxt
            ) {
                viewModel.samadSecondPassState.value = DataState.Success(viewModel.samadSecondPass)
            } else {
                viewModel.samadSecondPassState.value = DataState.Success(hiddenPassTxt)
            }
        }
    }

    private fun handleLogout() {
        binding.btnExit.setOnClickListener {
            viewModel.onLogout()
            val logoutIntent = Intent(requireContext(), LoginActivity::class.java)
            logoutIntent.flags = Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(logoutIntent)
        }
    }

    override fun onStop() {
        super.onStop()
        viewModel.samadSecondPassState.value = DataState.Success(getString(R.string.hidden_password))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}