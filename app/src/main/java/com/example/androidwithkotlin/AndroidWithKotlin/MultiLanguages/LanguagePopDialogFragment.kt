package com.example.androidwithkotlin.AndroidWithKotlin.MultiLanguages

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.databinding.FragmentLanguagePopDialogBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class LanguagePopDialogFragment(
    private val languageChangeListener: LanguageChangeListener
) : BottomSheetDialogFragment() {

    private var _binding: FragmentLanguagePopDialogBinding? = null
    private val binding get() = _binding!!

    var selectedLanguage: String = ""
    var selectedLanguageCode: String = ""

    companion object {
        const val TAG = "LanguagePopDialogFragment"

    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLanguagePopDialogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs = requireContext().getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
        val currentLanguage = prefs.getString("selected_language", "en") ?: "en"

        when (selectedLanguage) {
            resources.getString(R.string.english) -> {
                binding.rbEnglish.isChecked = true
            }

            resources.getString(R.string.hindi) -> {
                binding.rbHindi.isChecked = true
            }

            resources.getString(R.string.marathi) -> {
                binding.rbMarathi.isChecked = true
            }
        }

        binding.rgLanguage.setOnCheckedChangeListener { group, checkedId ->
            when (checkedId) {
                R.id.rbEnglish -> {
                    selectedLanguage = resources.getString(R.string.english)
                    selectedLanguageCode = "en"
                }

                R.id.rbHindi -> {
                    selectedLanguage = resources.getString(R.string.hindi)
                    selectedLanguageCode = "hi"
                }

                R.id.rbMarathi -> {
                    selectedLanguage = resources.getString(R.string.marathi)
                    selectedLanguageCode = "mr"
                }
            }
        }
        binding.btnSubmitLanguage.setOnClickListener {
            languageChangeListener.onSubmitButtonCLicked(
                AppLanguage(
                    selectedLanguage,
                    selectedLanguageCode
                )
            )
        }
    }

    interface LanguageChangeListener {
        fun onSubmitButtonCLicked(appLanguage: AppLanguage)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}