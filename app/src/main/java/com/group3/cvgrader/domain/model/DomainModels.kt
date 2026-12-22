package com.group3.cvgrader.domain.model

// 3 ngành hỗ trợ chấm điểm đa ngành
enum class IndustryType { IT, ACCOUNTING, LOGISTICS }

// Kết quả phân loại nhị phân (PASS >= 70 & Hard Gate đạt)
enum class Verdict { PASS, KO_PASS }

// Kết quả từng nhóm tiêu chí trong tổng 100 điểm
data class GroupScoreResult(
    val groupName: String,
    val score: Int,
    val maxScore: Int,
    val matchedKeywords: List<String>,
    val missingKeywords: List<String>
)

// Trạng thái điều kiện chặn cứng trước khi tính điểm
data class HardGateResult(
    val passed: Boolean,
    val reasons: List<String>
)

// Định nghĩa 1 nhóm tiêu chí lấy từ JSON / API
data class CriteriaGroup(
    val name: String,
    val weight: Int,
    val keywords: List<String>,
    val minMatchRequired: Int = 1
)

// Bộ tiêu chí đầy đủ cho 1 ngành
data class CriteriaProfile(
    val industry: IndustryType,
    val groups: List<CriteriaGroup>,
    val hardGateMinChars: Int = 80,
    val hardGateMaxJunkRatio: Float = 0.30f
)

// Kết quả 1 lần quét CV dùng xuyên suốt UI, ViewModel và Room
data class ScanResult(
    val id: Long = 0,
    val industry: IndustryType,
    val score: Int,
    val verdict: Verdict,
    val groupResults: List<GroupScoreResult>,
    val hardGate: HardGateResult,
    val rawOcrText: String,
    val createdAt: Long = System.currentTimeMillis()
)
