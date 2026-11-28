package com.debug.abdullah

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.debug.abdullah.databinding.ActivityMainBinding
import com.debug.abdullah.generator.DebugReportGenerator
import com.debug.abdullah.model.ReportConfig
import com.debug.abdullah.storage.ConfigPreferences
import com.debug.abdullah.storage.ExportResult
import com.debug.abdullah.storage.FileExporter

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var configPrefs: ConfigPreferences
    private val generator = DebugReportGenerator()

    private var currentOutput: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configPrefs = ConfigPreferences(this)

        restoreSavedInputs()
        setupListeners()
        updatePathLabel()

        // Generate initial report automatically on launch
        generateNewReport(autoExportIfEnabled = false)
    }

    private fun restoreSavedInputs() {
        val saved = configPrefs.loadConfig()
        binding.etPhone.setText(saved.phone)
        binding.etPn.setText(saved.pn)
        binding.etCCode.setText(saved.cCode)
        binding.etEntryPointNumber.setText(saved.entryPointNumber)
        binding.etDescription.setText(saved.description)
        binding.etVersion.setText(saved.version)
        binding.etEmail.setText(saved.email)
        binding.etMessage.setText(saved.message)
        binding.switchAutoExport.isChecked = configPrefs.isAutoExportEnabled()
    }

    private fun setupListeners() {
        binding.btnGenerate.setOnClickListener {
            generateNewReport(autoExportIfEnabled = binding.switchAutoExport.isChecked)
        }

        binding.btnCopy.setOnClickListener {
            if (currentOutput.isNotEmpty()) {
                copyToClipboard("Debug Info", currentOutput)
                showToast(getString(R.string.toast_copied))
            }
        }

        binding.btnExport.setOnClickListener {
            exportCurrentOutput(showSuccessToast = true)
        }

        binding.btnSyncPhone.setOnClickListener {
            syncFromPhoneField()
        }

        binding.btnResetDefaults.setOnClickListener {
            resetToDefaults()
        }

        binding.switchAutoExport.setOnCheckedChangeListener { _, isChecked ->
            configPrefs.setAutoExportEnabled(isChecked)
        }

        binding.tvExportPath.setOnClickListener {
            val path = FileExporter.getTargetFilePath(this)
            copyToClipboard("Export Path", path)
            showToast(getString(R.string.toast_path_copied))
        }
    }

    private fun readConfigFromUi(): ReportConfig {
        return ReportConfig(
            phone = binding.etPhone.text?.toString().orEmpty(),
            email = binding.etEmail.text?.toString().orEmpty(),
            message = binding.etMessage.text?.toString().orEmpty(),
            cCode = binding.etCCode.text?.toString().orEmpty(),
            description = binding.etDescription.text?.toString().orEmpty(),
            version = binding.etVersion.text?.toString().orEmpty(),
            entryPointNumber = binding.etEntryPointNumber.text?.toString().orEmpty(),
            pn = binding.etPn.text?.toString().orEmpty(),
            appPackage = ReportConfig.DEFAULT_APP_PACKAGE
        )
    }

    private fun generateNewReport(autoExportIfEnabled: Boolean) {
        val config = readConfigFromUi()
        configPrefs.saveConfig(config)

        val report = generator.generate(config)
        currentOutput = report.fullText

        binding.tvDeviceSummary.text = report.device.displayTitle
        binding.tvTimeSummary.text = report.timestampSgp
        binding.tvAnidSummary.text = report.anid
        binding.tvOutput.text = report.fullText

        if (autoExportIfEnabled) {
            exportCurrentOutput(showSuccessToast = false)
            showToast(getString(R.string.toast_generated_and_exported))
        }
    }

    private fun exportCurrentOutput(showSuccessToast: Boolean) {
        if (currentOutput.isEmpty()) return

        when (val result = FileExporter.exportDebugFile(this, currentOutput)) {
            is ExportResult.Success -> {
                binding.tvExportStatus.text = getString(
                    R.string.export_status_saved,
                    result.sizeBytes
                )
                if (showSuccessToast) {
                    showToast(getString(R.string.toast_exported, result.path))
                }
            }
            is ExportResult.Failure -> {
                binding.tvExportStatus.text = result.reason
                showToast(result.reason)
            }
        }
    }

    private fun syncFromPhoneField() {
        val rawPhone = binding.etPhone.text?.toString()?.trim().orEmpty()
        if (rawPhone.isEmpty()) {
            showToast(getString(R.string.toast_enter_phone_first))
            return
        }
        binding.etPn.setText(rawPhone)
        if (rawPhone.length > 3) {
            val prefix = rawPhone.substring(0, 3)
            val rest = rawPhone.substring(3)
            binding.etCCode.setText("$prefix $rest")
            binding.etEntryPointNumber.setText(rest)
        } else {
            binding.etCCode.setText(rawPhone)
            binding.etEntryPointNumber.setText(rawPhone)
        }
        showToast(getString(R.string.toast_synced))
    }

    private fun resetToDefaults() {
        val def = ReportConfig()
        binding.etPhone.setText(def.phone)
        binding.etPn.setText(def.pn)
        binding.etCCode.setText(def.cCode)
        binding.etEntryPointNumber.setText(def.entryPointNumber)
        binding.etDescription.setText(def.description)
        binding.etVersion.setText(def.version)
        binding.etEmail.setText(def.email)
        binding.etMessage.setText(def.message)
        configPrefs.saveConfig(def)
        generateNewReport(autoExportIfEnabled = false)
        showToast(getString(R.string.toast_reset))
    }

    private fun updatePathLabel() {
        binding.tvExportPath.text = FileExporter.getTargetFilePath(this)
    }

    private fun copyToClipboard(label: String, text: String) {
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
