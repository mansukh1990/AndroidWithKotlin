package com.example.androidwithkotlin.AndroidWithKotlin.TabHost

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.databinding.ActivityTabHostBinding
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class TabHost : AppCompatActivity() {

    private lateinit var binding: ActivityTabHostBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTabHostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupTabHost()
    }

    private fun setupTabHost() {
        val tabTitles = arrayOf(
            getString(R.string.home),
            getString(R.string.recent),
            getString(R.string.profile)
        )

        val fragments: List<Fragment> = listOf(
            HomeFragment(),
            RecentFragment(),
            ProfileFragment()
        )

        binding.viewPager.adapter = object : FragmentStateAdapter(this) {
            override fun getItemCount(): Int = fragments.size
            override fun createFragment(position: Int): Fragment = fragments[position]
        }

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = tabTitles[position]
        }.attach()

        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                tab?.text?.let { title ->
                    Toast.makeText(applicationContext, title, Toast.LENGTH_SHORT).show()
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }
}
