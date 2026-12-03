package com.example.androidwithkotlin.baseModel.ui.activity

import android.os.Bundle
import com.example.androidwithkotlin.Utils.Constant
import com.example.androidwithkotlin.baseModel.ui.base.BaseActivity
import com.example.androidwithkotlin.baseModel.ui.fragment.TwoFragment
import com.example.androidwithkotlin.databinding.ActivityTwoBinding

class TwoActivity : BaseActivity<ActivityTwoBinding>() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setToolbar()
        setToolbarTitle("Two Activity")
        updateToolbarIcon(Constant.ICON_BACK_ARROW)
    }

    override fun bindingInflater(): ActivityTwoBinding = ActivityTwoBinding.inflate(layoutInflater)

    override fun setupView(binding: ActivityTwoBinding) {
        addFragment(TwoFragment(), "FragmentTwo")
    }

    override fun setonClickListener() {
    }
}