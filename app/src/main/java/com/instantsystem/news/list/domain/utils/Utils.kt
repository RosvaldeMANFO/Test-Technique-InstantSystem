package com.instantsystem.news.list.domain.utils

import android.content.Context
import java.util.Locale

object Utils {

    fun Context.getDeviceLanguage(): String {
        val locale: Locale =
            resources.configuration.locales[0]
        return locale.toLanguageTag().lowercase()
    }
}