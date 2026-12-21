package com.example.androidwithkotlin.AndroidWithKotlin.AppBarLayoutWithViewPager

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.androidwithkotlin.databinding.ActivityAppBarLayoutWithViewPagerBinding
import com.google.android.material.tabs.TabLayoutMediator

class AppBarLayoutWithViewPager : AppCompatActivity() {

    private lateinit var binding: ActivityAppBarLayoutWithViewPagerBinding
    private lateinit var adapter: ViewsPagerAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAppBarLayoutWithViewPagerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        setupViewPager()
        setupTabLayout()
    }

    private fun setupViewPager() {
        adapter = ViewsPagerAdapter(this).apply {
            addFragment(GalleryFragment(), "Gallery")
            addFragment(AudioFragment(), "Audio")
            addFragment(VideoFragment(), "Video")
            addFragment(GalleryFragment(), "Gallery")
        }
        binding.viewPager.adapter = adapter
    }

    private fun setupTabLayout() {
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = adapter.getPageTitle(position)
        }.attach()
    }
}