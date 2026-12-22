package com.group3.cvgrader.ai

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import android.util.Log
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import com.group3.cvgrader.utils.LogTags
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

// Wrapper nhận diện văn bản on-device bằng Google ML Kit
class TextRecognizerHelper {

    private val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

    suspend fun recognizeFromBitmap(bitmap: Bitmap, rotationDegrees: Int): String {
        return processImage(InputImage.fromBitmap(bitmap, rotationDegrees))
    }

    suspend fun recognizeFromUri(context: Context, uri: Uri): String {
        return processImage(InputImage.fromFilePath(context, uri))
    }

    private suspend fun processImage(image: InputImage): String {
        return try {
            suspendCancellableCoroutine { continuation ->
                recognizer.process(image)
                    .addOnSuccessListener { visionText ->
                        Log.d(LogTags.MLKIT, "OCR thành công, length=${visionText.text.length}")
                        continuation.resume(visionText.text)
                    }
                    .addOnFailureListener { exception ->
                        Log.e(LogTags.MLKIT, "OCR thất bại", exception)
                        continuation.resumeWithException(exception)
                    }
            }
        } catch (e: CancellationException) {
            throw e // Bắt buộc rethrow để giữ cơ chế hủy coroutine
        }
    }
}
