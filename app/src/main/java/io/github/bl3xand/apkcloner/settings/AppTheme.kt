package io.github.bl3xand.apkcloner.settings

import android.content.Context
import androidx.annotation.StringRes
import androidx.appcompat.app.AppCompatDelegate
import io.github.bl3xand.apkcloner.R

/**
 * Whether the app is light or dark. By default it follows the system; a choice made here holds
 * for the app alone, whatever the rest of the phone is set to.
 */
enum class AppTheme(val nightMode: Int, @StringRes val title: Int) {
    SYSTEM(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM, R.string.theme_system),
    LIGHT(AppCompatDelegate.MODE_NIGHT_NO, R.string.theme_light),
    DARK(AppCompatDelegate.MODE_NIGHT_YES, R.string.theme_dark);

    /** Makes this the app's theme; the screens on show are built again in it. */
    fun apply() {
        if (AppCompatDelegate.getDefaultNightMode() != nightMode) AppCompatDelegate.setDefaultNightMode(nightMode)
    }

    companion object {
        /** Puts the stored choice in force; called once at start, before any screen is made. */
        fun applyStored(context: Context) = AppSettings(context).theme.apply()
    }
}
