package com.instantsystem.news.utils

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.Locale
import kotlin.text.format

object Utils {

    fun Context.getDeviceLanguage(): String {
        val locale: Locale =
            resources.configuration.locales[0]
        return locale.toLanguageTag().split("-").first()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun String.toIsoDateTime(): String {
        return try {
            val offsetDateTime = OffsetDateTime.parse(this)
            val outputFormatter = DateTimeFormatter.ofPattern(
                "MMM dd, yyyy HH:mm", Locale.getDefault()
            )
            offsetDateTime.format(outputFormatter)
        } catch (e: DateTimeParseException) {
            this
        }
    }
}