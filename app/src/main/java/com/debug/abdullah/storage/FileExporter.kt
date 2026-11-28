package com.debug.abdullah.storage

import android.content.Context
import java.io.File

sealed class ExportResult {
    data class Success(val path: String, val sizeBytes: Long) : ExportResult()
    data class Failure(val reason: String) : ExportResult()
}

object FileExporter {

    const val FILE_NAME = "debug.txt"

    fun getTargetFilePath(context: Context): String {
        val dir = context.getExternalFilesDir(null)
        return if (dir != null) {
            File(dir, FILE_NAME).absolutePath
        } else {
            "Android/data/${context.packageName}/files/$FILE_NAME"
        }
    }

    fun exportDebugFile(context: Context, content: String): ExportResult {
        return try {
            val targetDir = context.getExternalFilesDir(null)
                ?: return ExportResult.Failure("التخزين الخارجي غير متاح حالياً")

            if (!targetDir.exists()) {
                targetDir.mkdirs()
            }

            val targetFile = File(targetDir, FILE_NAME)
            targetFile.writeText(content, Charsets.UTF_8)

            ExportResult.Success(
                path = targetFile.absolutePath,
                sizeBytes = targetFile.length()
            )
        } catch (e: Exception) {
            ExportResult.Failure("فشل التصدير: ${e.message ?: "خطأ غير معروف"}")
        }
    }
}
