package com.example.androidwithkotlin.baseModel.ui.activity

import com.example.androidwithkotlin.Utils.Constant
import com.example.androidwithkotlin.baseModel.ui.base.BaseActivity
import com.example.androidwithkotlin.baseModel.ui.fragment.ThreeFragment
import com.example.androidwithkotlin.databinding.ActivityThreeBinding

class ThreeActivity : BaseActivity<ActivityThreeBinding>() {

    override fun bindingInflater(): ActivityThreeBinding =
        ActivityThreeBinding.inflate(layoutInflater)

    override fun setupView(binding: ActivityThreeBinding) {
        addFragment(ThreeFragment(), "ThreeFragment")
        setToolbar()
        setToolbarTitle("Three Activity")
        updateToolbarIcon(Constant.ICON_BACK_ARROW)

    }

    override fun setonClickListener() {

    }

}