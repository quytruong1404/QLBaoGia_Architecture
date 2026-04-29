package org.example.template_architecture.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "crm_quote_details")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class QuoteDetailDbEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "quote_id")
    private QuoteDbEntity quote; // Liên kết ngược lại Quote chính

    private Integer productId;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal discountPercent;
}