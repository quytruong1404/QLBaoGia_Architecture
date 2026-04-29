package org.example.template_architecture.presentation.controller;

import org.example.template_architecture.application.dto.PageResponse;
import org.example.template_architecture.application.dto.QuoteRequest;
import org.example.template_architecture.application.dto.QuoteResponse;
import org.example.template_architecture.application.input.*;
import org.example.template_architecture.application.mapper.QuoteMapper;
import org.example.template_architecture.domain.entity.Quote;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Sort;

import java.util.List;

@RestController
@RequestMapping("/api/quotes")
public class QuoteController {

    private final ICreateQuote createQuoteUseCase;
    private final IGetAllQuotes getAllQuotesUseCase;
    private final IDeleteQuote deleteQuoteUseCase;
    private final IUpdateQuote updateQuoteUseCase;
    private final IGetQuote getQuoteUseCase;
    private final QuoteMapper quoteMapper;

    public QuoteController(ICreateQuote createQuoteUseCase, IGetAllQuotes getAllQuotesUseCase, IDeleteQuote deleteQuoteUseCase, IUpdateQuote updateQuoteUseCase, IGetQuote getQuoteUseCase,
                           QuoteMapper quoteMapper) {
        this.createQuoteUseCase = createQuoteUseCase;
        this.getAllQuotesUseCase = getAllQuotesUseCase;
        this.deleteQuoteUseCase = deleteQuoteUseCase;
        this.updateQuoteUseCase = updateQuoteUseCase;
        this.getQuoteUseCase = getQuoteUseCase;
        this.quoteMapper = quoteMapper;
    }

    @PostMapping
    public ResponseEntity<QuoteResponse> createQuote(@RequestBody QuoteRequest request) {
        return ResponseEntity.ok(createQuoteUseCase.execute(request));
    }

    @GetMapping
    public ResponseEntity<PageResponse<QuoteResponse>> getAllQuotes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            // THÊM DÒNG NÀY: Để nhận từ khóa tìm kiếm từ trình duyệt
            @RequestParam(required = false) String keyword
    ) {
        // 1. Tạo đối tượng phân trang và sắp xếp
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        // 2. TRUYỀN CẢ 2 THAM SỐ: Đây là chỗ fix lỗi "differ in length"
        return ResponseEntity.ok(getAllQuotesUseCase.execute(pageable, keyword));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuote(@PathVariable Integer id) {
        deleteQuoteUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<QuoteResponse> updateQuote(
            @PathVariable Integer id,
            @RequestBody QuoteRequest request
    ) {
        // Gọi Use Case xử lý
        return ResponseEntity.ok(updateQuoteUseCase.execute(id, request));
    }
    @GetMapping("/{id}")
    public ResponseEntity<QuoteResponse> getQuoteById(@PathVariable int id) {
        // Phải map từ Domain sang DTO trước khi trả về
        Quote quote = getQuoteUseCase.execute(id);
        return ResponseEntity.ok(quoteMapper.toResponse(quote));
    }

}