package com.debug.abdullah.storage

import android.content.Context
import com.debug.abdullah.model.ReportConfig

class ConfigPreferences(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun saveConfig(config: ReportConfig) {
        prefs.edit()
            .putString(KEY_PHONE, config.phone)
            .putString(KEY_EMAIL, config.email)
            .putString(KEY_MESSAGE, config.message)
            .putString(KEY_CCODE, config.cCode)
            .putString(KEY_DESCRIPTION, config.description)
            .putString(KEY_VERSION, config.version)
            .putString(KEY_ENTRY_POINT, config.entryPointNumber)
            .putString(KEY_PN, config.pn)
            .apply()
    }

    fun loadConfig(): ReportConfig {
        return ReportConfig(
            phone = prefs.getString(KEY_PHONE, ReportConfig.DEFAULT_PHONE) ?: ReportConfig.DEFAULT_PHONE,
            email = prefs.getString(KEY_EMAIL, ReportConfig.DEFAULT_EMAIL) ?: ReportConfig.DEFAULT_EMAIL,
            message = prefs.getString(KEY_MESSAGE, ReportConfig.DEFAULT_MESSAGE) ?: ReportConfig.DEFAULT_MESSAGE,
            cCode = prefs.getString(KEY_CCODE, ReportConfig.DEFAULT_CCODE) ?: ReportConfig.DEFAULT_CCODE,
            description = prefs.getString(KEY_DESCRIPTION, ReportConfig.DEFAULT_DESCRIPTION) ?: ReportConfig.DEFAULT_DESCRIPTION,
            version = prefs.getString(KEY_VERSION, ReportConfig.DEFAULT_VERSION) ?: ReportConfig.DEFAULT_VERSION,
            entryPointNumber = prefs.getString(KEY_ENTRY_POINT, ReportConfig.DEFAULT_ENTRY_POINT_NUMBER) ?: ReportConfig.DEFAULT_ENTRY_POINT_NUMBER,
            pn = prefs.getString(KEY_PN, ReportConfig.DEFAULT_PN) ?: ReportConfig.DEFAULT_PN,
            appPackage = ReportConfig.DEFAULT_APP_PACKAGE
        )
    }

    fun isAutoExportEnabled(): Boolean = prefs.getBoolean(KEY_AUTO_EXPORT, true)

    fun setAutoExportEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_AUTO_EXPORT, enabled).apply()
    }

    companion object {
        private const val PREFS_NAME = "debug_generator_prefs"
        private const val KEY_PHONE = "phone"
        private const val KEY_EMAIL = "email"
        private const val KEY_MESSAGE = "message"
        private const val KEY_CCODE = "ccode"
        private const val KEY_DESCRIPTION = "description"
        private const val KEY_VERSION = "version"
        private const val KEY_ENTRY_POINT = "entry_point"
        private const val KEY_PN = "pn"
        private const val KEY_AUTO_EXPORT = "auto_export"
    }
}
