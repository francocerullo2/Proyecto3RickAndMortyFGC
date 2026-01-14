package com.example.proyecto3rickandmorty

import android.os.Bundle
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import com.example.proyecto3rickandmorty.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.open_drawer,
            R.string.close_drawer
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Fragment inicial: Episodios
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, EpisodesFragment())
            .commit()

        binding.navView.setNavigationItemSelectedListener { item ->

            when (item.itemId) {

                R.id.nav_episodes -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, EpisodesFragment())
                        .commit()
                }

                R.id.nav_stats -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, StatsFragment())
                        .commit()
                }

                R.id.nav_settings -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, SettingsFragment())
                        .commit()
                }

                R.id.nav_about -> {
                    AboutDialogFragment().show(
                        supportFragmentManager,
                        "AboutDialog"
                    )
                }
            }

            binding.drawerLayout.closeDrawers()
            true
        }
    }
}


