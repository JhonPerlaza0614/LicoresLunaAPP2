package com.licoresluna2.views

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.licoresluna2.LicoresLunaApp
import com.licoresluna2.utils.SessionManager

abstract class BaseActivity : AppCompatActivity() {

    private var appliedFontScale: Float = 1.0f

    override fun attachBaseContext(newBase: Context) {
        val scale = getSavedFontScale(newBase)
        val config = Configuration(newBase.resources.configuration).apply {
            fontScale = scale
        }
        super.attachBaseContext(newBase.createConfigurationContext(config))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        appliedFontScale = getSavedFontScale(this)
        super.onCreate(savedInstanceState)
    }

    override fun onResume() {
        super.onResume()
        val currentSavedScale = getSavedFontScale(this)
        if (currentSavedScale != appliedFontScale) {
            recreate()
        }
    }

    private fun getSavedFontScale(context: Context): Float {
        return (context.applicationContext as LicoresLunaApp)
            .sessionManager
            .getFontScale()
            .coerceIn(SessionManager.FONT_SCALE_SMALL, SessionManager.FONT_SCALE_LARGE)
    }
}