package org.example.template_architecture.infrastructure.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Interface này tận dụng sức mạnh của Spring Data JPA để thực hiện các thao tác CRUD.
 * Nó làm việc trực tiếp với QuoteDbEntity (Persistence Entity).
 */
@Repository
public interface QuoteJpaRepository extends JpaRepository<QuoteDbEntity, Integer> {

    // Tìm kiếm mã báo giá (không phân biệt hoa thường) và phân trang
    Page<QuoteDbEntity> findByQuoteNumberContainingIgnoreCase(String quoteNumber, Pageable pageable);
    Optional<QuoteDbEntity> findByQuoteNumber(String quoteNumber);

}