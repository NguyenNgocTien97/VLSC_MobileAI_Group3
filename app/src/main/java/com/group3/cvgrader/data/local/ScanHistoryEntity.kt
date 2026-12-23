package com.group3.cvgrader.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// Bảng lưu lịch sử các lần quét CV trong Room Database
@Entity(tableName = "scan_history")
data class ScanHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val industry: String,
    val score: Int,
    val verdict: String,
    val groupResultsJson: String,
    val hardGatePassed: Boolean,
    val hardGateReasonsJson: String,
    val rawOcrText: String,
    val createdAt: Long
)
