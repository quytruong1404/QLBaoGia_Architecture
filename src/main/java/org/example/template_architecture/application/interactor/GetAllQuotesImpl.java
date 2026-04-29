package org.example.template_architecture.application.interactor;

import lombok.RequiredArgsConstructor;
import org.example.template_architecture.application.dto.PageResponse;
import org.example.template_architecture.application.dto.QuoteResponse;
import org.example.template_architecture.application.input.IGetAllQuotes;
import org.example.template_architecture.application.mapper.QuoteMapper;
import org.example.template_architecture.domain.entity.Quote;
import org.example.template_architecture.domain.repository.QuoteRepository;
import org.example.template_architecture.infrastructure.mock.MockDataStorage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor // Tự động tạo constructor cho các trường final để tránh lỗi khởi tạo
public class GetAllQuotesImpl implements IGetAllQuotes {

    private final QuoteRepository quoteRepository;
    private final QuoteMapper quoteMapper;

    @Override
    public PageResponse<QuoteResponse> execute(Pageable pageable, String keyword) {
        // 1. Kiểm tra keyword để quyết định lấy tất cả hay tìm kiếm
        Page<Quote> quotePage;

        if (keyword != null && !keyword.isEmpty()) {
            quotePage = quoteRepository.findByQuoteNumberContainingIgnoreCase(keyword, pageable);
        } else {
            quotePage = quoteRepository.findAll(pageable);
        }

        // 2. Đổ tên khách hàng giả từ MockDataStorage
        quotePage.getContent().forEach(quote -> {
            String name = MockDataStorage.CUSTOMERS.get(quote.getLeadId());
            quote.setCustomerName(name != null ? name : "Khách mới #" + quote.getLeadId());
        });

        // 3. Map sang Response DTO
        List<QuoteResponse> content = quotePage.getContent().stream()
                .map(quoteMapper::toResponse) // Dùng đúng tên biến quoteMapper
                .collect(Collectors.toList());

        return new PageResponse<>(
                content,
                quotePage.getNumber(),
                quotePage.getSize(),
                quotePage.getTotalElements(),
                quotePage.getTotalPages(),
                quotePage.isLast()
        );
    }
}