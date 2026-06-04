package com.banyumas.tourism.ui.main

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.banyumas.tourism.databinding.ActivityMainBinding
import com.banyumas.tourism.ui.home.HomeFragment
import com.banyumas.tourism.ui.favorite.FavoriteFragment
import com.banyumas.tourism.ui.explore.ExploreFragment
import com.banyumas.tourism.ui.profile.ProfileFragment
import com.banyumas.tourism.ui.login.LoginActivity

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val homeFragment by lazy { HomeFragment() }
    private val favoriteFragment by lazy { FavoriteFragment() }
    private val exploreFragment by lazy { ExploreFragment() }
    private val profileFragment by lazy { ProfileFragment() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNavigation()
        
        if (savedInstanceState == null) {
            loadFragment(homeFragment)
            binding.bottomNav.selectedItemId = com.banyumas.tourism.R.id.nav_home
        }
    }

    private fun setupBottomNavigation() {
        binding.bottomNav.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                com.banyumas.tourism.R.id.nav_home -> {
                    loadFragment(homeFragment)
                    true
                }
                com.banyumas.tourism.R.id.nav_favorite -> {
                    loadFragment(favoriteFragment)
                    true
                }
                com.banyumas.tourism.R.id.nav_explore -> {
                    loadFragment(exploreFragment)
                    true
                }
                com.banyumas.tourism.R.id.nav_profile -> {
                    loadFragment(profileFragment)
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(com.banyumas.tourism.R.id.fragment_container, fragment)
            .commit()
    }

    fun navigateToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
