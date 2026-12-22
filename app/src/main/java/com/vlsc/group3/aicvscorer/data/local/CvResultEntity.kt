package com.vlsc.group3.aicvscorer.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cv_results")
data class CvResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val industry: String,        // Ngành: CNTT, Kế toán, Logistics
    val score: Int,              // Thang điểm 100
    val isPassed: Boolean,       // >= 70 là PASS
    val feedback: String,        // Nhận xét / chi tiết điểm
    val rawText: String,         // Nội dung OCR từ CV
    val createdAt: Long = System.currentTimeMillis()
)
