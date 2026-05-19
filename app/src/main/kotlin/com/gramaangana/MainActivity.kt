package com.gramaangana

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.gramaangana.databinding.ActivityMainBinding
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navView: BottomNavigationView = binding.navView
        val isAdmin = intent.getBooleanExtra("IS_ADMIN", false)

        if (isAdmin) {
            navView.menu.clear()
            navView.inflateMenu(R.menu.bottom_nav_admin_menu)
        } else {
            navView.menu.clear()
            navView.inflateMenu(R.menu.bottom_nav_menu)
        }

        val navController = findNavController(R.id.nav_host_fragment_activity_main)
        
        // Pass the menu IDs to AppBarConfiguration
        val appBarConfiguration = if (isAdmin) {
            AppBarConfiguration(
                setOf(
                    R.id.navigation_home, R.id.navigation_booking, R.id.navigation_donate, R.id.navigation_about, R.id.navigation_admin_panel
                )
            )
        } else {
            AppBarConfiguration(
                setOf(
                    R.id.navigation_home, R.id.navigation_booking, R.id.navigation_donate, R.id.navigation_about
                )
            )
        }

        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_logout -> {
                logout()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun logout() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_activity_main)
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}
