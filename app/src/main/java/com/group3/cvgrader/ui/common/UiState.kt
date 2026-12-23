package com.group3.cvgrader.ui.common

// Contract trạng thái giao diện dùng chung cho ViewModel và Fragment
sealed class UiState<out T> {
    data object Loading : UiState<Nothing>()
    data class Success<T>(
        val data: T,
        val isFromCache: Boolean = false // true khi đang dùng dữ liệu offline từ Room
    ) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}
