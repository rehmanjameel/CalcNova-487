package com.cn.calcnova487.utils


import android.content.Context
import androidx.appcompat.app.AppCompatDelegate

object ThemeManager {

    private const val PREF_NAME = "theme_pref"
    private const val KEY_THEME = "theme"

    const val LIGHT = 0
    const val DARK = 1
    const val SYSTEM = 2

    /**
     * Call before setContentView()
     */
    fun applyTheme(context: Context) {

        val pref = context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )

        when (pref.getInt(KEY_THEME, SYSTEM)) {

            LIGHT -> {
                AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_NO
                )
            }

            DARK -> {
                AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_YES
                )
            }

            SYSTEM -> {
                AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
                )
            }
        }
    }

    /**
     * Save selected theme
     */
    fun setTheme(
        context: Context,
        theme: Int
    ) {

        context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )
            .edit()
            .putInt(KEY_THEME, theme)
            .apply()

        applyTheme(context)
    }

    /**
     * Returns current theme
     */
    fun getCurrentTheme(context: Context): Int {

        return context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        ).getInt(KEY_THEME, SYSTEM)
    }

}