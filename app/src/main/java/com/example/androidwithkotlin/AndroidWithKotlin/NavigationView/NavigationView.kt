package com.example.androidwithkotlin.AndroidWithKotlin.NavigationView

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.databinding.ActivityNavigationViewBinding

class NavigationView : AppCompatActivity() {

    private lateinit var binding: ActivityNavigationViewBinding

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNavigationViewBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        setSupportActionBar(binding.toolbar)

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        appBarConfiguration = AppBarConfiguration(
            setOf(R.id.nav_home, R.id.nav_gallery, R.id.nav_slideshow),
            binding.drawerLayout
        )

        setupActionBarWithNavController(navController, appBarConfiguration)
        setupNavigationMenu()
    }

    private fun setupNavigationMenu() {
        binding.navDrawer.setupWithNavController(navController)
        binding.navDrawer.setNavigationItemSelectedListener { menuItem ->
            val handled = NavigationUI.onNavDestinationSelected(menuItem, navController)
            if (handled) {
                Toast.makeText(
                    applicationContext,
                    "${menuItem.title} Selected ",
                    Toast.LENGTH_SHORT
                ).show()
                closeDrawer()
            }
            handled
        }
    }

    private fun closeDrawer() {
        binding.drawerLayout.closeDrawer(GravityCompat.START)
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }
}
