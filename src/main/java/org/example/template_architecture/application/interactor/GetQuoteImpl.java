package org.example.template_architecture.application.interactor;

import lombok.RequiredArgsConstructor;
import org.example.template_architecture.application.input.IGetQuote;
import org.example.template_architecture.domain.entity.Quote;
import org.example.template_architecture.domain.repository.QuoteRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetQuoteImpl implements IGetQuote {

    private final QuoteRepository quoteRepository;

    @Override
    public Quote execute(int id) {
        // Tìm báo giá trong DB, nếu không thấy thì quăng lỗi
        return quoteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy báo giá với ID: " + id));
    }
}