package org.example.template_architecture.domain.repository;

import org.example.template_architecture.domain.entity.Quote;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface QuoteRepository {
    Quote save(Quote quote);
    Optional<Quote> findById(int id);
    Page<Quote> findAll(Pageable pageable);
    void deleteById(Integer id);
    Page<Quote> findByQuoteNumberContainingIgnoreCase(String keyword, Pageable pageable);
}