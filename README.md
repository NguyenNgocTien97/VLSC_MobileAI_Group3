# Ứng dụng Chấm điểm CV Tự động với AI 

## 1. Giới thiệu đề tài
Ứng dụng di động hỗ trợ phân tích và chấm điểm mức độ phù hợp giữa CV ứng viên và mô tả công việc (JD) bằng AI. Ứng dụng tự động trích xuất nội dung từ CV (ảnh chụp hoặc file), đánh giá điểm số, chỉ ra kỹ năng còn thiếu và đề xuất cải thiện cụ thể. Người dùng mục tiêu là sinh viên mới ra trường, ứng viên ngành CNTT và nhà tuyển dụng cần sàng lọc nhanh hồ sơ.

## 2. Thành viên & Phân công 
| Họ và tên | MSSV       | Vai trò |
| :--- |:-----------| :--- |
| Nguyễn Ngọc Tiến | 2500113793 | **Tech Lead / AI & Networking** – Kiến trúc repo, tích hợp Gemini API, review PR |
| Đỗ Minh Khoa | 2500114713 | **Room DB / UI & Kiểm thử** – Lưu lịch sử chấm điểm, thiết kế UI kết quả, kiểm thử |
| Hoàng Khương Duy | 2500114656 | **AI & Networking / CameraX + ML Kit** – Quét/chụp CV bản in, OCR trích xuất văn bản |

## 3. Hướng AI dự kiến tích hợp
- **Gemini API (Text/Multimodal):** Đọc hiểu nội dung CV đối chiếu với JD để chấm điểm và đưa ra gợi ý chỉnh sửa.
- **CameraX + ML Kit (OCR):** Quét trực tiếp CV bản giấy từ camera điện thoại và chuyển thành văn bản.