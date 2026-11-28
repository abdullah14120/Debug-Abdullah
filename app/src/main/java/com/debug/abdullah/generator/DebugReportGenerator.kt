package com.debug.abdullah.generator

import com.debug.abdullah.data.DeviceRepository
import com.debug.abdullah.model.DeviceProfile
import com.debug.abdullah.model.ReportConfig
import java.security.SecureRandom
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.UUID

data class GeneratedReport(
    val fullText: String,
    val device: DeviceProfile,
    val timestampSgp: String,
    val anid: String
)

class DebugReportGenerator {

    private val secureRandom = SecureRandom()
    private var lastDeviceIndex = -1
    private var lastAnid = ""

    private val missingPermissions = listOf(
        "android.permission.RECEIVE_SMS",
        "android.permission.GET_ACCOUNTS",
        "android.permission.FOREGROUND_SERVICE_DATA_SYNC",
        "android.permission.ACCESS_COARSE_LOCATION",
        "android.permission.ACCESS_FINE_LOCATION",
        "android.permission.CAMERA",
        "android.permission.RECORD_AUDIO",
        "android.permission.READ_EXTERNAL_STORAGE",
        "android.permission.DETECT_SCREEN_CAPTURE",
        "com.google.android.apps.aicore.service.BIND_SERVICE",
        "android.permission.BLUETOOTH_CONNECT",
        "com.amazon.device.messaging.permission.RECEIVE",
        "android.permission.NEARBY_WIFI_DEVICES",
        "android.permission.ACCESS_LOCAL_NETWORK",
        "android.permission.READ_PHONE_STATE",
        "android.permission.READ_PHONE_NUMBERS",
        "android.permission.FOREGROUND_SERVICE_MICROPHONE",
        "android.permission.FOREGROUND_SERVICE_CAMERA",
        "android.permission.FOREGROUND_SERVICE_MEDIA_PROJECTION",
        "android.permission.FOREGROUND_SERVICE_PHONE_CALL",
        "android.permission.SCHEDULE_EXACT_ALARM",
        "android.permission.WRITE_EXTERNAL_STORAGE",
        "android.permission.CALL_PHONE",
        "android.permission.DETECT_SCREEN_RECORDING",
        "android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK",
        "android.permission.ACCESS_MEDIA_LOCATION",
        "android.permission.FOREGROUND_SERVICE_LOCATION",
        "android.permission.INSTALL_SHORTCUT",
        "android.permission.READ_CONTACTS",
        "android.permission.READ_BASIC_PHONE_STATE",
        "android.permission.SEND_SMS",
        "android.permission.WRITE_CONTACTS",
        "android.permission.READ_MEDIA_AUDIO",
        "android.permission.READ_MEDIA_IMAGES",
        "android.permission.READ_MEDIA_VIDEO",
        "android.permission.READ_MEDIA_VISUAL_USER_SELECTED",
        "android.permission.POST_NOTIFICATIONS",
        "android.permission.REQUEST_INSTALL_PACKAGES",
        "com.sec.android.provider.badge.permission.WRITE",
        "com.htc.launcher.permission.READ_SETTINGS",
        "com.htc.launcher.permission.UPDATE_SHORTCUT",
        "com.sonyericsson.home.permission.BROADCAST_BADGE",
        "com.sonymobile.home.permission.PROVIDER_INSERT_BADGE",
        "com.huawei.android.launcher.permission.READ_SETTINGS",
        "com.huawei.android.launcher.permission.WRITE_SETTINGS",
        "com.huawei.android.launcher.permission.CHANGE_BADGE",
        "com.whatsapp.permission.REGISTRATION",
        "com.whatsapp.sticker.READ",
        "android.permission.ANSWER_PHONE_CALLS",
        "android.permission.READ_CALL_LOG",
        "android.permission.RUN_USER_INITIATED_JOBS",
        "com.facebook.services.identity.FEO2"
    ).joinToString(", ")

    fun generate(config: ReportConfig): GeneratedReport {
        val device = pickNextDevice()
        val singaporeTimestamp = getSingaporeIsoTimestamp()
        val anid = generateValidAnid()

        // Generate realistic storage space values (8 GB - 140 GB)
        val builtInBytes = nextLongInRange(8_000_000_000L, 140_000_000_000L)
        val diffBytes = nextLongInRange(10_000_000L, 45_000_000L)
        val removableBytes = (builtInBytes - diffBytes).coerceAtLeast(1_000_000_000L)

        val builtInSpace = formatSpace(builtInBytes)
        val removableSpace = formatSpace(removableBytes)

        val cleanPhone = config.phone.trim().ifEmpty { ReportConfig.DEFAULT_PHONE }
        val cleanEmail = config.email.trim().ifEmpty { ReportConfig.DEFAULT_EMAIL }
        val cleanMessage = config.message.trim().ifEmpty { ReportConfig.DEFAULT_MESSAGE }

        val rawVersion = config.version.trim().ifEmpty { ReportConfig.DEFAULT_VERSION }
        val safeCCode = escapeJson(config.cCode.trim().ifEmpty { ReportConfig.DEFAULT_CCODE })
        val safeDescription = escapeJson(config.description.trim().ifEmpty { ReportConfig.DEFAULT_DESCRIPTION })
        val safeVersion = escapeJson(rawVersion)
        val safeEntryPoint = escapeJson(config.entryPointNumber.trim().ifEmpty { ReportConfig.DEFAULT_ENTRY_POINT_NUMBER })
        val safePn = escapeJson(config.pn.trim().ifEmpty { ReportConfig.DEFAULT_PN })
        val safeAppPkg = escapeJson(config.appPackage.trim().ifEmpty { ReportConfig.DEFAULT_APP_PACKAGE })

        val escapedBuild = escapeJsonWithSlashes(device.build)
        val userAgent = escapeJsonWithSlashes(
            "whatsapp/$rawVersion Android/${device.os} Device/${device.manufacturer}-${device.model}"
        )

        val userContextValue = "{\\\"Entry point\\\":\\\"VerifyPhoneNumber\\\\\\/onVerifyVoiceOrFlashResponse\\\\\\/method= $safeEntryPoint\\\"}"

        val output = buildString {
            appendLine("=== PHONE ===")
            appendLine(cleanPhone)
            appendLine("=== EMAIL ===")
            appendLine(cleanEmail)
            appendLine("=== MESSAGE ===")
            appendLine(cleanMessage)
            appendLine()
            appendLine("=== DEBUG_INFO ===")
            appendLine("{")
            appendLine(" \"AR Class\": \"0\",")
            appendLine(" \"App\": \"$safeAppPkg\",")
            appendLine(" \"Architecture\": \"${escapeJson(device.architecture)}\",")
            appendLine(" \"Board\": \"${escapeJson(device.board)}\",")
            appendLine(" \"Build\": \"$escapedBuild\",")
            appendLine(" \"CCode\": \"$safeCCode\",")
            appendLine(" \"CPU ABI\": \"${escapeJson(device.cpuAbi)}\",")
            appendLine(" \"Carrier\": \"\",")
            appendLine(" \"Description\": \"$safeDescription\",")
            appendLine(" \"Device\": \"${escapeJson(device.device)}\",")
            appendLine(" \"Device ID\": 0,")
            appendLine(" \"Device ISO8601\": \"$singaporeTimestamp\",")
            appendLine(" \"Email OTP status\": \"email_otp_not_eligible\",")
            appendLine(" \"Embeddings Index\": \"state: NOT_STARTED, progress: 0, finished: --, last updated: --\",")
            appendLine(" \"Is Foldable\": ${device.isFoldable},")
            appendLine(" \"Is Tablet\": ${device.isTablet},")
            appendLine(" \"Kernel\": \"Unknown release unknown version\",")
            appendLine(" \"LC\": \"US\",")
            appendLine(" \"LG\": \"en\",")
            appendLine(" \"Manufacturer\": \"${escapeJson(device.manufacturer)}\",")
            appendLine(" \"Missing Permissions\": \"$missingPermissions\",")
            appendLine(" \"Model\": \"${escapeJson(device.model)}\",")
            appendLine(" \"Network Type\": \"U.N.K.N.O.W.N.\",")
            appendLine(" \"OS\": \"${escapeJson(device.os)}\",")
            appendLine(" \"PSI abprops:\": \", semantic_search_enabled:false\",")
            appendLine(" \"Phone Type\": \"G.S.M.\",")
            appendLine(" \"Product\": \"${escapeJson(device.product)}\",")
            appendLine(" \"Radio MCC-MNC\": \"N\\/A\",")
            appendLine(" \"SIM MCC-MNC\": \"N\\/A\",")
            appendLine(" \"Target\": \"release\",")
            appendLine(" \"Version\": \"$safeVersion\",")
            appendLine(" \"Debug info\": \"unregistered\",")
            appendLine(" \"MDEnabled\": true,")
            appendLine(" \"Status Infra migration state:\": \"readEnabled: true, writeEnabled: true, sendEnabled: true, recvEnabled: true\",")
            appendLine(" \"HasMdCompanion\": false,")
            appendLine(" \"Context\": \"verify-sms\",")
            appendLine(" \"useragent\": \"$userAgent\",")
            appendLine(" \"Socket Conn\": \"DN\",")
            appendLine(" \"Free Space Built-In\": \"$builtInSpace\",")
            appendLine(" \"Free Space Removable\": \"$removableSpace\",")
            appendLine(" \"Smb count\": \"0\",")
            appendLine(" \"Ent count\": \"0\",")
            appendLine(" \"Connection\": \"W.I.F.I.\",")
            appendLine(" \"Diagnostic Codes\": \"FE-GDE FE-GDC FE-VIDC FE-SMSRTV \",")
            appendLine(" \"Sim\": \"null 1\",")
            appendLine(" \"Network metered\": \"608:true;609:false\",")
            appendLine(" \"Network restricted\": \"608:false;609:false\",")
            appendLine(" \"Data roaming\": \"false\",")
            appendLine(" \"Tel roaming\": \"false\",")
            appendLine(" \"ABprops hash state\": \"unregistered\",")
            appendLine(" \"anid\": \"$anid\",")
            appendLine(" \"XPMigrated\": \"no\",")
            appendLine(" \"i2aAttempted\": false,")
            appendLine(" \"Screen reader\": false,")
            appendLine(" \"Fingerprint eligible\": true,")
            appendLine(" \"Last local backup time\": \"never\",")
            appendLine(" \"Google account added\": false,")
            appendLine(" \"Groups media visibility\": \"default\",")
            appendLine(" \"Individual media visibility\": \"default\",")
            appendLine(" \"In scoped mode\": true,")
            appendLine(" \"Has unexpected .nomedia\": false,")
            appendLine(" \"User context\": \"$userContextValue\",")
            appendLine(" \"Is Companion\": false,")
            appendLine(" \"Has Wear OS Companion\": false,")
            appendLine(" \"saga_copy\": \"true\",")
            appendLine(" \"pn\": \"$safePn\"")
            append("}")
        }

        return GeneratedReport(
            fullText = output,
            device = device,
            timestampSgp = singaporeTimestamp,
            anid = anid
        )
    }

    /**
     * Generates a cryptographically strong RFC 4122 UUID v4 (lowercase)
     * validated for version 4 and IETF variant 2, never repeating consecutive values.
     */
    fun generateValidAnid(): String {
        var candidate: String
        do {
            val uuid = UUID.randomUUID()
            candidate = uuid.toString().lowercase(Locale.US)
        } while (candidate == lastAnid || uuid.version() != 4 || uuid.variant() != 2)

        lastAnid = candidate
        return candidate
    }

    private fun pickNextDevice(): DeviceProfile {
        val list = DeviceRepository.devices
        if (list.size <= 1) return list.first()

        var nextIndex: Int
        do {
            nextIndex = secureRandom.nextInt(list.size)
        } while (nextIndex == lastDeviceIndex)

        lastDeviceIndex = nextIndex
        return list[nextIndex]
    }

    private fun getSingaporeIsoTimestamp(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS'+0800'", Locale.US)
        sdf.timeZone = TimeZone.getTimeZone("Asia/Singapore")
        return sdf.format(Date())
    }

    private fun nextLongInRange(minInclusive: Long, maxExclusive: Long): Long {
        val bound = maxExclusive - minInclusive
        val positive = secureRandom.nextLong() and Long.MAX_VALUE
        return minInclusive + (positive % bound)
    }

    private fun formatSpace(bytes: Long): String {
        val gb = bytes / 1_000_000_000.0
        return String.format(Locale.US, "%d (%.2f GB)", bytes, gb)
    }

    private fun escapeJson(value: String): String {
        return value
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\n", "\\n")
            .replace("\r", "\\r")
            .replace("\t", "\\t")
    }

    private fun escapeJsonWithSlashes(value: String): String {
        return escapeJson(value).replace("/", "\\/")
    }
}
