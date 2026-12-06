package com.example.jomsharemakan.camera

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import java.io.ByteArrayOutputStream

class ImageProcessor {

    fun compressBitmapToBase64(
        bitmap: Bitmap,
        maxWidth: Int = 800,
        quality: Int = 70
    ): String {
        val ratio = bitmap.width.toFloat() / bitmap.height.toFloat()
        val targetWidth = minOf(bitmap.width, maxWidth)
        val targetHeight = (targetWidth / ratio).toInt().coerceAtLeast(1)

        val scaled = Bitmap.createScaledBitmap(bitmap, targetWidth, targetHeight, true)
        val outputStream = ByteArrayOutputStream()
        scaled.compress(Bitmap.CompressFormat.JPEG, quality, outputStream)
        val bytes = outputStream.toByteArray()
        return Base64.encodeToString(bytes, Base64.DEFAULT)
    }

    fun decodeBase64ToBitmap(base64String: String): Bitmap? {
        if (base64String.isBlank()) return null
        return try {
            val bytes = Base64.decode(base64String, Base64.DEFAULT)
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
        } catch (e: Exception) {
            null
        }
    }
}