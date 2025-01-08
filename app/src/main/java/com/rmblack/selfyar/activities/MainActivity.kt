package com.rmblack.selfyar.activities

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.GravityCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.databinding.DataBindingUtil
import androidx.drawerlayout.widget.DrawerLayout.DrawerListener
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.rmblack.selfyar.R
import com.rmblack.selfyar.databinding.ActivityMainBinding
import com.rmblack.selfyar.databinding.DrawerHeaderBinding
import com.rmblack.selfyar.utils.Utilities
import com.rmblack.selfyar.utils.createNotificationChannel
import com.rmblack.selfyar.viewmodels.MainViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.runBlocking

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()

    private lateinit var binding: ActivityMainBinding

    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        createNotificationChannel()

        runBlocking {
            val accessToken = viewModel.getAccessToken()
            if (accessToken.isBlank()) {
                val intent = Intent(applicationContext, LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            }
        }

        askNotificationPermission()

        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        binding.lifecycleOwner = this

        setUpStatusBarColor()
        setUpNavigationBarColor()
        setUpDrawerHeader()
        setUpNavigation()
        setUpToolbar()
        setUpOnBackPressed()
        setUpDrawerLayout()
    }

    private fun setUpStatusBarColor() {
        window.statusBarColor = Utilities.getThemeColor(
            com.google.android.material.R.attr.backgroundColor,
            this
        )
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = true
    }

    private fun setUpNavigationBarColor() {
        window.navigationBarColor = Utilities.getThemeColor(
            com.google.android.material.R.attr.colorPrimary,
            this
        )
    }

    private fun setUpDrawerHeader() {
        val headerBinding: DrawerHeaderBinding = DataBindingUtil.inflate(
            layoutInflater,
            R.layout.drawer_header,
            null,
            false
        )
        headerBinding.vm = viewModel
        headerBinding.lifecycleOwner = this
        binding.navigationView.addHeaderView(headerBinding.root)
    }

    private fun setUpNavigation() {
        val navHostFragment =
            supportFragmentManager
                .findFragmentById(R.id.main_nav_host)
                    as NavHostFragment
        navController = navHostFragment.navController
        binding.navigationView.setupWithNavController(navController)
    }

    private fun setUpToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)
        setToggleForDrawer()
        setupHomeBtn()
    }

    private fun setToggleForDrawer() {
        val toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()
    }

    private fun setupHomeBtn() {
        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.home_fragment -> {
                    binding.btnHome.visibility = View.GONE
                }

                else -> {
                    binding.btnHome.visibility = View.VISIBLE
                }
            }
        }
        binding.btnHome.setOnClickListener {
            navController.navigate(R.id.navigate_home)
        }
    }

    private fun setUpOnBackPressed() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (binding.drawerLayout.isOpen) {
                    binding.drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    finish()
                }
            }
        })
    }

    private fun setUpDrawerLayout() {
        binding.drawerLayout.setScrimColor(Color.TRANSPARENT)
        anchorMainToNavView()
        viewModel.getProfile()
    }

    private fun anchorMainToNavView() {
        binding.drawerLayout.addDrawerListener(object : DrawerListener {
            override fun onDrawerSlide(drawerView: View, slideOffset: Float) {
                binding.main.apply {
                    translationX = -drawerView.width * slideOffset
                }
            }

            override fun onDrawerOpened(drawerView: View) {}

            override fun onDrawerClosed(drawerView: View) {}

            override fun onDrawerStateChanged(newState: Int) {}

        })
    }

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) {}

    private fun askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (
                ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) !=
                PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

}