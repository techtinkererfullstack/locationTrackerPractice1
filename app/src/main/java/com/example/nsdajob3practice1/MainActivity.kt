package com.example.nsdajob3practice1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import com.example.nsdajob3practice1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Get the NavController from the FragmentContainerView
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        // 2. Define Top-Level Destinations
        // These are the screens where you DON'T want a back arrow to appear
        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.navigation_friends,
                R.id.navigation_maps,
                R.id.navigation_profile,
                R.id.navigation_menu
            )
        )

        // 3. Link everything
        // This syncs the Toolbar title with the current fragment name
        binding.topAppBar.setupWithNavController(navController, appBarConfiguration)

        // This syncs the BottomNav clicks with fragment switching
        binding.bottomNavigation.setupWithNavController(navController)
    }
}