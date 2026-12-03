package com.example.androidwithkotlin.baseModel.ui.activity

import android.content.Intent
import android.os.Bundle
import com.example.androidwithkotlin.Utils.Constant
import com.example.androidwithkotlin.baseModel.ui.base.BaseActivity
import com.example.androidwithkotlin.databinding.ActivityBaseMainBinding

class BaseMainActivity : BaseActivity<ActivityBaseMainBinding>() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setToolbar()
        setToolbarTitle("Home Activity")
        updateToolbarIcon(Constant.ICON_MENU, {
            startActivity(Intent(this, ThreeActivity::class.java))
        })

    }

    override fun bindingInflater(): ActivityBaseMainBinding =
        ActivityBaseMainBinding.inflate(layoutInflater)

    override fun setupView(binding: ActivityBaseMainBinding) {

    }


    override fun setonClickListener() {
        binding.btnActivityOne.setOnClickListener {
            startActivity(Intent(this, OneActivity::class.java))
        }
        binding.btnActivityTwo.setOnClickListener {
            startActivity(Intent(this, TwoActivity::class.java))
        }
    }
}