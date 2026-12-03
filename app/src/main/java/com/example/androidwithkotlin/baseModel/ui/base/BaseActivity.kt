package com.example.androidwithkotlin.baseModel.ui.base

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.Utils.Constant

abstract class BaseActivity<VB : ViewBinding> : AppCompatActivity() {

    lateinit var binding: VB

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = bindingInflater()
        setContentView(binding.root)

        setupView(binding)
        setonClickListener()
    }

    abstract fun bindingInflater(): VB
    abstract fun setupView(binding: VB)

    abstract fun setonClickListener()

    fun setToolbar() {
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        toolbar?.let {
            setSupportActionBar(it)
        }
    }

    fun setToolbarTitle(title: String) {
        val toolbarTitle = findViewById<TextView>(R.id.toolbarTitle)
        toolbarTitle?.text = title
    }

    fun updateToolbarIcon(icon: String, onMenuClick: (() -> Unit)? = null) {
        val toolbar = findViewById<Toolbar>(R.id.toolbar) ?: return
        when (icon) {
            Constant.ICON_BACK_ARROW -> {
                supportActionBar?.setDisplayHomeAsUpEnabled(true)
                toolbar.setNavigationIcon(R.drawable.baseline_arrow_back_24)
                toolbar.navigationIcon?.setTint(ContextCompat.getColor(this, R.color.white))
                toolbar.setNavigationOnClickListener {
                    onBackPressedDispatcher.onBackPressed()
                }
            }

            Constant.ICON_MENU -> {
                supportActionBar?.setDisplayHomeAsUpEnabled(true)
                toolbar.setNavigationIcon(R.drawable.ic_menu)
                toolbar.navigationIcon?.setTint(ContextCompat.getColor(this, R.color.white))
                toolbar.setNavigationOnClickListener {
                    onMenuClick?.invoke()
                }
            }
        }
    }

    fun addFragment(
        fragment: Fragment,
        fragmentTag: String,
    ) {
        supportFragmentManager
            .beginTransaction()
            .add(R.id.fragment_container, fragment, fragmentTag)
            .commit()

    }
}