package com.group3.cvgrader.ui.viewmodel

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.group3.cvgrader.ai.CvScorer
import com.group3.cvgrader.ai.TextRecognizerHelper
import com.group3.cvgrader.domain.model.CriteriaGroup
import com.group3.cvgrader.domain.model.CriteriaProfile
import com.group3.cvgrader.domain.model.IndustryType
import com.group3.cvgrader.domain.model.ScanResult
import com.group3.cvgrader.ui.common.UiState
import com.group3.cvgrader.utils.LogTags
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// ViewModel điều phối luồng: Ảnh -> ML Kit OCR -> CvScorer -> UiState
class ScanViewModel : ViewModel() {

    private val ocrHelper = TextRecognizerHelper()
    private val scorer = CvScorer()

    private val _uiState = MutableStateFlow<UiState<ScanResult>>(UiState.Loading)
    val uiState: StateFlow<UiState<ScanResult>> = _uiState.asStateFlow()

    fun processScan(bitmap: Bitmap, rotationDegrees: Int, industry: IndustryType) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                // Chạy tác vụ nặng ở background thread (Dispatchers.IO)
                val result = withContext(Dispatchers.IO) {
                    val rawText = ocrHelper.recognizeFromBitmap(bitmap, rotationDegrees)
                    scorer.score(rawText, defaultProfile(industry))
                }
                _uiState.value = UiState.Success(result, isFromCache = true)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(LogTags.MLKIT, "Lỗi xử lý scan từ Bitmap", e)
                _uiState.value = UiState.Error(e.message ?: "Không thể nhận diện ảnh CV")
            }
        }
    }

    fun processScanFromUri(context: Context, uri: Uri, industry: IndustryType) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val result = withContext(Dispatchers.IO) {
                    val rawText = ocrHelper.recognizeFromUri(context, uri)
                    scorer.score(rawText, defaultProfile(industry))
                }
                _uiState.value = UiState.Success(result, isFromCache = true)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(LogTags.MLKIT, "Lỗi xử lý scan từ Uri", e)
                _uiState.value = UiState.Error(e.message ?: "Không thể đọc ảnh từ thư viện")
            }
        }
    }

    // Profile tạm thời cho mốc Buổi 11; Buổi 12 sẽ thay bằng CvRepository (Retrofit + Room cache)
    private fun defaultProfile(industry: IndustryType): CriteriaProfile {
        return CriteriaProfile(
            industry = industry,
            groups = listOf(
                CriteriaGroup("Thông tin liên hệ", 20, listOf("@", "email", "github", "linkedin")),
                CriteriaGroup("Kỹ năng chuyên môn", 40, listOf("kotlin", "sql", "git", "api", "excel", "erp")),
                CriteriaGroup("Kinh nghiệm & Dự án", 40, listOf("dự án", "project", "kinh nghiệm", "202"))
            )
        )
    }
}
