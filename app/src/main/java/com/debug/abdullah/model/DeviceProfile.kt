package com.debug.abdullah.model

data class DeviceProfile(
    val manufacturer: String,
    val model: String,
    val device: String,
    val product: String,
    val board: String,
    val os: String,
    val build: String,
    val architecture: String = "aarch64",
    val cpuAbi: String = "arm64-v8a",
    val isFoldable: Boolean = false,
    val isTablet: Boolean = false
) {
    val displayTitle: String
        get() = "${manufacturer.replaceFirstChar { it.uppercase() }} $model (Android $os)"
}
