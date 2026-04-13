package com.example.appforhr

import android.content.Context
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

fun saveImageToInternalStorage(context: Context, uri: Uri): String? {
    return try {

        val inputStream = context.contentResolver.openInputStream(uri) ?: return null

        val dir = File(context.filesDir, "employee_photos")
        if (!dir.exists()) dir.mkdir()

        // 🔥 определяем расширение
        val extension = when (context.contentResolver.getType(uri)) {
            "image/png" -> ".png"
            "image/jpeg" -> ".jpg"
            else -> ".jpg"
        }

        val file = File(dir, "emp_${System.currentTimeMillis()}$extension")

        val outputStream = FileOutputStream(file)

        inputStream.copyTo(outputStream)

        inputStream.close()
        outputStream.close()

        file.absolutePath

    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}