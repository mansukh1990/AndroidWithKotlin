package com.example.androidwithkotlin.baseModel.ui.activity

import android.os.Bundle
import com.example.androidwithkotlin.Utils.Constant
import com.example.androidwithkotlin.baseModel.ui.base.BaseActivity
import com.example.androidwithkotlin.baseModel.ui.fragment.OneFragment
import com.example.androidwithkotlin.databinding.ActivityOneBinding

class OneActivity : BaseActivity<ActivityOneBinding>() {


    override fun bindingInflater(): ActivityOneBinding = ActivityOneBinding.inflate(layoutInflater)

    override fun setupView(binding: ActivityOneBinding) {
        setToolbar()
        setToolbarTitle("One Activity")
        updateToolbarIcon(Constant.ICON_BACK_ARROW)
        addFragment(OneFragment(), "OneFragment")
    }


    override fun setonClickListener() {

    }
}