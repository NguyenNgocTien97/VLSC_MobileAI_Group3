package com.vlsc.group3.aicvscorer.ui.result

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.vlsc.group3.aicvscorer.data.local.AppDatabase
import com.vlsc.group3.aicvscorer.data.local.CvResultEntity
import com.vlsc.group3.aicvscorer.databinding.FragmentResultBinding
import kotlinx.coroutines.launch

class ResultFragment : Fragment() {

    private var _binding: FragmentResultBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Nhận dữ liệu từ màn hình trước (hoặc dùng dữ liệu mẫu để test)
        val industry = arguments?.getString("industry") ?: "CNTT"
        val score = arguments?.getInt("score", 0) ?: 0
        val feedback = arguments?.getString("feedback") ?: "Chưa có nhận xét."
        val rawText = arguments?.getString("rawText") ?: ""
        val isPassed = score >= 70

        binding.tvIndustry.text = "Ngành: $industry"
        binding.tvScore.text = "$score / 100"
        binding.tvStatus.text = if (isPassed) "PASS" else "FAIL"
        binding.tvStatus.setTextColor(
            if (isPassed) Color.parseColor("#2E7D32") else Color.parseColor("#C62828")
        )
        binding.tvFeedback.text = feedback

        binding.btnSaveResult.setOnClickListener {
            val entity = CvResultEntity(
                industry = industry,
                score = score,
                isPassed = isPassed,
                feedback = feedback,
                rawText = rawText
            )
            lifecycleScope.launch {
                val db = AppDatabase.getDatabase(requireContext())
                db.cvResultDao().insert(entity)
                Toast.makeText(requireContext(), "Đã lưu kết quả!", Toast.LENGTH_SHORT).show()
                binding.btnSaveResult.isEnabled = false
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
