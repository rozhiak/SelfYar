package com.rmblack.selfyar.activities

import android.content.Intent
import android.os.Bundle
import android.view.ViewGroup
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowInsetsControllerCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.github.razir.progressbutton.bindProgressButton
import com.rmblack.selfyar.R
import com.rmblack.selfyar.databinding.ActivityLoginBinding
import com.rmblack.selfyar.utils.SnackBarUtil
import com.rmblack.selfyar.utils.Utilities
import com.rmblack.selfyar.viewmodels.LoginViewModel
import com.rmblack.selfyar.viewmodels.data.ButtonState
import dagger.hilt.android.AndroidEntryPoint
import eightbitlab.com.blurview.RenderScriptBlur
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_login)
        binding.vm = viewModel
        binding.lifecycleOwner = this
        setUpStatusBarColor()
        setUpNavigationBarColor()
        setUpEnterBtn()
        observeLoginState()
        observeErrorMsg()
        setUpBlurView()
    }

    private fun setUpStatusBarColor() {
        window.statusBarColor = Utilities.getThemeColor(
            com.google.android.material.R.attr.colorPrimary,
            this
        )
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = false
    }

    private fun setUpNavigationBarColor() {
        window.navigationBarColor = Utilities.getThemeColor(
            com.google.android.material.R.attr.backgroundColor,
            this
        )
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightNavigationBars =
            true
    }

    private fun setUpEnterBtn() {
        bindProgressButton(binding.enterBtn)

        binding.enterBtn.setOnClickListener {
            viewModel.enterBtnState.value =
                ButtonState.Loading(LoginViewModel.EnterButtonText.LOADING.text)

            viewModel.login()
        }
    }

    private fun observeLoginState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.loginState.collect { state ->
                    if (state) {
                        val intent = Intent(applicationContext, MainActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        startActivity(intent)
                    }
                }
            }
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

    private fun setUpBlurView() {
        val radius = 25f
        val decorView = window.decorView
        val rootView = decorView.findViewById<ViewGroup>(android.R.id.content)
        val windowBackground = decorView.background
        @Suppress("DEPRECATION")
        binding.blurView.setupWith(rootView, RenderScriptBlur(this))
            .setFrameClearDrawable(windowBackground)
            .setBlurRadius(radius)
    }

}