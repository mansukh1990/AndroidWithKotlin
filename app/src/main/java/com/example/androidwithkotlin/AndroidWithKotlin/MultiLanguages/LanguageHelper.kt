package com.example.androidwithkotlin.AndroidWithKotlin.MultiLanguages

import android.content.Context
import android.content.ContextWrapper
import java.util.Locale

class LanguageHelper {
    companion object {
        fun changeLanguage(context: Context, languageCode: String): ContextWrapper {

            var contextNew = context
            val resources = contextNew.resources
            val configuration = resources.configuration
            val systemLocale = configuration.locales[0]

            if (languageCode.isNotEmpty() && languageCode != systemLocale.language) {
                val locale = Locale.forLanguageTag(languageCode.replace('_', '-'))
                Locale.setDefault(locale)
                configuration.setLocale(locale)
                contextNew = contextNew.createConfigurationContext(configuration)
            }
            return ContextWrapper(contextNew)

        }
    }
}