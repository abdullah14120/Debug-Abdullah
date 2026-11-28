package com.debug.abdullah.model

data class ReportConfig(
    val phone: String = DEFAULT_PHONE,
    val email: String = DEFAULT_EMAIL,
    val message: String = DEFAULT_MESSAGE,
    val cCode: String = DEFAULT_CCODE,
    val description: String = DEFAULT_DESCRIPTION,
    val version: String = DEFAULT_VERSION,
    val entryPointNumber: String = DEFAULT_ENTRY_POINT_NUMBER,
    val pn: String = DEFAULT_PN,
    val appPackage: String = DEFAULT_APP_PACKAGE
) {
    companion object {
        const val DEFAULT_PHONE = "111111111111"
        const val DEFAULT_EMAIL = "atnfsek@gmail.com"
        const val DEFAULT_MESSAGE = "hi"
        const val DEFAULT_CCODE = "111 111111111"
        const val DEFAULT_DESCRIPTION = "1.0"
        const val DEFAULT_VERSION = "1.0"
        const val DEFAULT_ENTRY_POINT_NUMBER = "111111111"
        const val DEFAULT_PN = "111111111111"
        const val DEFAULT_APP_PACKAGE = "com.whatsapp"
    }
}
