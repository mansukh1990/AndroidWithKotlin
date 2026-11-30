package com.example.androidwithkotlin.AndroidWithKotlin.MultiLanguages

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.databinding.ActivityMultiLanguagesBinding
import kotlinx.coroutines.launch

class MultiLanguagesActivity : AppCompatActivity(),
    LanguagePopDialogFragment.LanguageChangeListener {

    private lateinit var binding: ActivityMultiLanguagesBinding
    private lateinit var dialogFragment: LanguagePopDialogFragment
    private lateinit var settingManager: SettingManager
    private var selectedLanguage: String = ""
    private var selectedLanguageCode: String = ""


    override fun attachBaseContext(newBase: Context?) {
        newBase?.let { context ->
            settingManager = SettingManager(context)
            val appLanguage = settingManager.currentLanguage
            selectedLanguage = appLanguage.selectedLanguage
            selectedLanguageCode = appLanguage.selectedLanguageCode

            LanguageHelper.changeLanguage(context, selectedLanguageCode)


        }
        super.attachBaseContext(newBase)

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMultiLanguagesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        dialogFragment = LanguagePopDialogFragment(this)

        binding.btnChangeImage.setOnClickListener {
            if (!dialogFragment.isAdded) {
                dialogFragment.selectedLanguage = selectedLanguage
                dialogFragment.selectedLanguageCode = selectedLanguageCode
                dialogFragment.show(supportFragmentManager, LanguagePopDialogFragment.TAG)
            }
        }
        binding.imgNext.setOnClickListener {
            startActivity(Intent(this, LanguageDetailActivity::class.java))
        }
        observeSelectedLanguage()
    }

    private fun observeSelectedLanguage() {
        lifecycleScope.launch {
            settingManager.observeSelectedLanguage().collect {
                if (selectedLanguageCode != it.selectedLanguageCode) {
                    restartActivity()

                }
            }
        }
    }

    @Suppress("DEPRECATION")
    private fun restartActivity() {
        startActivity(Intent(this, MultiLanguagesActivity::class.java))
        overridePendingTransition(0, 0)
        finish()
        overridePendingTransition(0, 0)
    }

    override fun onSubmitButtonCLicked(appLanguage: AppLanguage) {
        if (dialogFragment.isAdded) {
            dialogFragment.dismiss()
        }
        if (selectedLanguageCode != appLanguage.selectedLanguageCode) {
            lifecycleScope.launch {
                settingManager.saveSelectedLanguage(appLanguage)
            }
        }
    }
}