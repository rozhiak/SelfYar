package com.rmblack.selfyar.activities

import android.content.Intent
import android.os.Bundle
import android.view.ViewGroup
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowInsetsControllerCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.lifecycleScope
import com.github.razir.progressbutton.bindProgressButton
import com.rmblack.selfyar.R
import com.rmblack.selfyar.databinding.ActivityLoginBinding
import com.rmblack.selfyar.utils.Utilities
import com.rmblack.selfyar.viewmodels.LoginViewModel
import com.rmblack.selfyar.viewmodels.data.ButtonState
import dagger.hilt.android.AndroidEntryPoint
import eightbitlab.com.blurview.RenderScriptBlur
import kotlinx.coroutines.delay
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
        setUpBlurView()

        // just for test
        binding.enterBtn.setOnClickListener {
            val intent = Intent(applicationContext, MainActivity::class.java)
            startActivity(intent)
        }
        //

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

            // TODO perform enter process.

            // Delete this code
            lifecycleScope.launch {
                delay(3000)
                viewModel.enterBtnState.value =
                    ButtonState.Enabled(LoginViewModel.EnterButtonText.ENTER.text)
            }
            //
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