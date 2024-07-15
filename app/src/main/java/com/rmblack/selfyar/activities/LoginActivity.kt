package com.rmblack.selfyar.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.rmblack.selfyar.R

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setUpStatusBarColor()
        setUpNavigationBarColor()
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
}