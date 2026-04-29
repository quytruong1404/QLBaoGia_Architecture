package org.example.template_architecture.application.interactor;

import lombok.RequiredArgsConstructor;
import org.example.template_architecture.application.dto.QuoteRequest;
import org.example.template_architecture.application.dto.QuoteResponse;
import org.example.template_architecture.application.input.IUpdateQuote;
import org.example.template_architecture.application.mapper.QuoteMapper;
import org.example.template_architecture.domain.entity.Quote;
import org.example.template_architecture.domain.repository.QuoteRepository;

import java.util.Arrays;
import java.util.List;

@RequiredArgsConstructor
public class UpdateQuoteImpl implements IUpdateQuote {
    private final QuoteRepository quoteRepository;
    private final QuoteMapper quoteMapper;

    @Override
    public QuoteResponse execute(Integer id, QuoteRequest request) {
        // 1. Kiểm tra tồn tại
        Quote oldQuote = quoteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy báo giá ID: " + id));

        // 2. RÀNG BUỘC: Không cho sửa nếu đã Approved
        if ("Approved".equals(oldQuote.getApprovalStatus())) {
            throw new RuntimeException("Quy tắc: Không thể chỉnh sửa báo giá đã được duyệt nội bộ!");
        }

        // 3. VALIDATE NGHIỆP VỤ (Ngày tháng, trạng thái...)
        validateRequest(request);

        // 4. THỰC HIỆN CẬP NHẬT
        // Đảm bảo mapper đã map cả danh sách items từ request vào newQuote
        Quote newQuote = quoteMapper.toEntity(request);
        newQuote.setId(id);

        // QUAN TRỌNG: Gọi hàm tính toán để lấp đầy total_amount, tax_amount, discount_amount, grand_total
        // Trước khi lưu xuống Database
        newQuote.calculateTotals();

        // 5. Lưu xuống Database
        Quote savedQuote = quoteRepository.save(newQuote);

        // Trả về DTO đã có đầy đủ tiền nong cho giao diện
        return quoteMapper.toResponse(savedQuote);
    }

    // Tách hàm validate để code sạch hơn
    private void validateRequest(QuoteRequest request) {
        if (request.getValidUntil() != null && request.getValidUntil().isBefore(request.getQuoteDate())) {
            throw new RuntimeException("Ngày hết hạn phải sau hoặc bằng ngày lập báo giá.");
        }
        List<String> restrictedStages = Arrays.asList("Negotiating", "Sent", "Accepted");
        if (!"Approved".equals(request.getApprovalStatus()) && restrictedStages.contains(request.getStage())) {
            throw new RuntimeException("Cần duyệt nội bộ trước khi chuyển sang giai đoạn: " + request.getStage());
        }
    }
}