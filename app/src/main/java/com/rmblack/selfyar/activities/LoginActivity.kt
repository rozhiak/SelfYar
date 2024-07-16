package com.rmblack.selfyar.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.lifecycleScope
import com.github.razir.progressbutton.bindProgressButton
import com.rmblack.selfyar.R
import com.rmblack.selfyar.databinding.ActivityLoginBinding
import com.rmblack.selfyar.viewmodels.BuyViewModel
import com.rmblack.selfyar.viewmodels.LoginViewModel
import com.rmblack.selfyar.viewmodels.data.ButtonState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_login)
        binding.vm = viewModel
        binding.lifecycleOwner = this
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setUpStatusBarColor()
        setUpNavigationBarColor()
        setUpEnterBtn()
    }

    private fun setUpStatusBarColor() {
        window.statusBarColor = ContextCompat.getColor(this, R.color.login_status_bar_color)
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = false
    }

    private fun setUpNavigationBarColor() {
        window.navigationBarColor = ContextCompat.getColor(this, R.color.login_navigation_bar_color)
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightNavigationBars =
            true
    }

    private fun setUpEnterBtn() {
        bindProgressButton(binding.enterBtn)

        binding.enterBtn.setOnClickListener {
            viewModel.enterBtnState.value = ButtonState.Loading(LoginViewModel.EnterButtonText.LOADING.text)

            // TODO perform enter process.

            // Delete this code
            lifecycleScope.launch {
                delay(3000)
                viewModel.enterBtnState.value = ButtonState.Enabled(LoginViewModel.EnterButtonText.ENTER.text)
            }
            //
        }
    }

}