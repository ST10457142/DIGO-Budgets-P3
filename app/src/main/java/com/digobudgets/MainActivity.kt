package com.digobudgets

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.digobudgets.databinding.ActivityMainBinding
import com.digobudgets.utils.SessionManager

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var appBarConfig: AppBarConfiguration
    private lateinit var session: SessionManager

    private val topLevel = setOf(
        R.id.dashboardFragment,
        R.id.expensesFragment,
        R.id.categoriesFragment,
        R.id.budgetFragment,
        R.id.reportsFragment
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        session = SessionManager(this)

        setSupportActionBar(binding.toolbar)

        val navHost = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHost.navController

        appBarConfig = AppBarConfiguration(topLevel)
        setupActionBarWithNavController(navController, appBarConfig)
        binding.bottomNav.setupWithNavController(navController)

        navController.addOnDestinationChangedListener { _, dest, _ ->
            val isTopLevel = dest.id in topLevel
            binding.bottomNav.visibility = if (isTopLevel) View.VISIBLE else View.GONE
            binding.toolbar.visibility = if (dest.id == R.id.loginFragment) View.GONE else View.VISIBLE
            invalidateOptionsMenu()
        }

        if (!session.isLoggedIn()) {
            navController.navigate(R.id.loginFragment)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        val destId = navController.currentDestination?.id
        if (destId in topLevel) {
            menuInflater.inflate(R.menu.toolbar_menu, menu)
        }
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_logout -> {
                session.clearSession()
                navController.navigate(R.id.loginFragment)
                true
            }
            R.id.graphFragment -> {
                navController.navigate(R.id.graphFragment)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onSupportNavigateUp(): Boolean =
        navController.navigateUp(appBarConfig) || super.onSupportNavigateUp()
}
