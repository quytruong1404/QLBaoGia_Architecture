package org.example.template_architecture.application.interactor;

import org.example.template_architecture.application.input.IDeleteQuote;
import org.example.template_architecture.domain.entity.Quote;
import org.example.template_architecture.domain.repository.QuoteRepository;
import org.example.template_architecture.infrastructure.persistence.QuoteDbEntity;

public class DeleteQuoteImpl implements IDeleteQuote {
    private final QuoteRepository quoteRepository;

    public DeleteQuoteImpl(QuoteRepository quoteRepository) {
        this.quoteRepository = quoteRepository;
    }

    @Override
    public void execute(Integer id) {
        // 1. Sửa QuoteDbEntity thành Quote (Domain Entity)
        Quote quote = quoteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy báo giá"));

        // 2. Kiểm tra trạng thái dựa trên Domain Object
        if ("Approved".equals(quote.getApprovalStatus())) {
            throw new RuntimeException("Không thể xóa báo giá đã duyệt!");
        }

        // 3. Gọi hàm deleteById đã được thêm vào interface
        quoteRepository.deleteById(id);
    }
}