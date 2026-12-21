package com.example.androidwithkotlin.AndroidWithKotlin.AppBarLayoutWithViewPager

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewsPagerAdapter : FragmentStateAdapter {

    private val fragmentList = ArrayList<Fragment>()
    private val titleList = ArrayList<String>()

    constructor(fragmentActivity: FragmentActivity) : super(fragmentActivity)
    constructor(fragment: Fragment) : super(fragment)
    constructor(fragmentManager: FragmentManager, lifecycle: Lifecycle) : super(fragmentManager, lifecycle)

    override fun getItemCount(): Int = fragmentList.size

    override fun createFragment(position: Int): Fragment = fragmentList[position]

    fun addFragment(fragment: Fragment, title: String = "") {
        fragmentList.add(fragment)
        titleList.add(title)
    }

    fun getPageTitle(position: Int): String = titleList.getOrNull(position) ?: ""
}