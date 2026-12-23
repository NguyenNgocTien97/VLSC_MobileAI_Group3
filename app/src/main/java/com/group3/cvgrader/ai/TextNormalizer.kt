package com.group3.cvgrader.ai

// Chuẩn hóa văn bản OCR trước khi kiểm tra Hard Gate và đối chiếu từ khóa
object TextNormalizer {

    fun normalize(rawText: String): String {
        return rawText
            .lowercase()
            .replace(Regex("[\\r\\n\\t]+"), " ") // Gộp xuống dòng/tab thành khoảng trắng
            .replace(Regex("\\s+"), " ")         // Chuẩn hóa nhiều khoảng trắng liên tiếp
            .trim()
    }

    fun junkRatio(normalized: String): Float {
        if (normalized.isEmpty()) return 1f
        val validChars = normalized.count { it.isLetterOrDigit() || it.isWhitespace() || it in "@._-:/" }
        val junkChars = normalized.length - validChars
        return junkChars.toFloat() / normalized.length.toFloat()
    }
}
