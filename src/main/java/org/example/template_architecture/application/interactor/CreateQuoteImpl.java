package org.example.template_architecture.application.interactor;

import lombok.RequiredArgsConstructor;
import org.example.template_architecture.application.dto.QuoteRequest;
import org.example.template_architecture.application.dto.QuoteResponse;
import org.example.template_architecture.application.input.ICreateQuote;
import org.example.template_architecture.application.mapper.QuoteMapper;
import org.example.template_architecture.domain.entity.Quote;
import org.example.template_architecture.domain.entity.QuoteDetail;
import org.example.template_architecture.domain.repository.QuoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor // Sử dụng Lombok để tự động tạo Constructor
public class CreateQuoteImpl implements ICreateQuote {
    private final QuoteRepository quoteRepository;
    private final QuoteMapper quoteMapper;

    @Override
    public QuoteResponse execute(QuoteRequest request) {
        // 1. Chuyển thông tin chung từ DTO sang Domain Entity
        Quote quote = quoteMapper.toEntity(request);

        // 2. XỬ LÝ CHI TIẾT SẢN PHẨM: Đảm bảo dữ liệu không bị "rơi"
        if (request.getItems() != null && !request.getItems().isEmpty()) {
            List<QuoteDetail> details = request.getItems().stream()
                    .map(itemDto -> {
                        QuoteDetail detail = new QuoteDetail();
                        detail.setProductId(itemDto.getProductId());
                        detail.setQuantity(itemDto.getQuantity());
                        detail.setUnitPrice(itemDto.getUnitPrice());
                        detail.setDiscountPercent(itemDto.getDiscountPercent());
                        // Gán ID báo giá (nếu có) hoặc để Hibernate tự xử lý qua Cascade
                        return detail;
                    }).collect(Collectors.toList());

            quote.setDetails(details); // Gắn danh sách sản phẩm vào báo giá
        }

        // 3. KIỂM TRA TÍNH HỢP LỆ (VALIDATION)
        validateQuote(quote, request);

        // 4. TÍNH TOÁN TỰ ĐỘNG TRÊN SERVER
        quote.calculateTotals();

        // 5. LƯU XUỐNG DATABASE
        Quote savedQuote = quoteRepository.save(quote);

        // 6. Trả về kết quả đã map sang DTO để hiển thị thông báo thành công
        return quoteMapper.toResponse(savedQuote);
    }

    private void validateQuote(Quote quote, QuoteRequest request) {
        // Kiểm tra danh sách sản phẩm
        if (quote.getDetails() == null || quote.getDetails().isEmpty()) {
            throw new RuntimeException("⚠️ Lỗi: Báo giá phải có ít nhất một sản phẩm!");
        }

        // Kiểm tra logic ngày tháng
        if (request.getValidUntil() != null && request.getValidUntil().isBefore(request.getQuoteDate())) {
            throw new RuntimeException("⚠️ Lỗi: Ngày hết hạn không thể trước ngày lập báo giá!");
        }

        // Ràng buộc Trạng thái duyệt vs Giai đoạn bán hàng
        List<String> restrictedStages = List.of("Negotiating", "Sent", "Accepted");
        boolean isNotApproved = !"Approved".equals(request.getApprovalStatus());

        if (isNotApproved && restrictedStages.contains(request.getStage())) {
            throw new RuntimeException("⚠️ Quy tắc: Cần duyệt nội bộ trước khi sang giai đoạn: " + request.getStage());
        }
    }
}