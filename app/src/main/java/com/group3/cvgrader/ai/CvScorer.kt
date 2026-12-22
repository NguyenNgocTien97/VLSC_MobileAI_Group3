package com.group3.cvgrader.ai

import com.group3.cvgrader.domain.model.CriteriaProfile
import com.group3.cvgrader.domain.model.GroupScoreResult
import com.group3.cvgrader.domain.model.HardGateResult
import com.group3.cvgrader.domain.model.ScanResult
import com.group3.cvgrader.domain.model.Verdict

// Engine chấm điểm CV thuần logic, không phụ thuộc Android Context để dễ unit test
class CvScorer {

    fun score(rawText: String, profile: CriteriaProfile): ScanResult {
        val normalized = TextNormalizer.normalize(rawText)
        val hardGate = evaluateHardGate(normalized, profile)

        // Dừng sớm nếu không đạt Hard Gate để tránh chấm điểm sai trên ảnh nhiễu
        if (!hardGate.passed) {
            return ScanResult(
                industry = profile.industry,
                score = 0,
                verdict = Verdict.KO_PASS,
                groupResults = emptyList(),
                hardGate = hardGate,
                rawOcrText = rawText
            )
        }

        val groupResults = profile.groups.map { group ->
            val matched = group.keywords.filter { normalized.contains(it.lowercase()) }
            val missing = group.keywords.filterNot { it in matched }
            val ratio = if (group.keywords.isEmpty()) 0f else matched.size.toFloat() / group.keywords.size
            val groupScore = (ratio * group.weight).toInt().coerceIn(0, group.weight)

            GroupScoreResult(
                groupName = group.name,
                score = groupScore,
                maxScore = group.weight,
                matchedKeywords = matched,
                missingKeywords = missing
            )
        }

        val totalScore = groupResults.sumOf { it.score }.coerceIn(0, 100)
        val verdict = if (totalScore >= 70) Verdict.PASS else Verdict.KO_PASS

        return ScanResult(
            industry = profile.industry,
            score = totalScore,
            verdict = verdict,
            groupResults = groupResults,
            hardGate = hardGate,
            rawOcrText = rawText
        )
    }

    private fun evaluateHardGate(normalized: String, profile: CriteriaProfile): HardGateResult {
        val reasons = mutableListOf<String>()
        if (normalized.length < profile.hardGateMinChars) {
            reasons.add("Văn bản quá ngắn (< ${profile.hardGateMinChars} ký tự).")
        }
        val junk = TextNormalizer.junkRatio(normalized)
        if (junk > profile.hardGateMaxJunkRatio) {
            reasons.add("Tỷ lệ ký tự nhiễu cao (${(junk * 100).toInt()}%).")
        }
        return HardGateResult(passed = reasons.isEmpty(), reasons = reasons)
    }
}
