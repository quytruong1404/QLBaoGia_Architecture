package org.example.template_architecture.application.dto;

import lombok.*;
import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class QuoteItemResponse {
    private int productId;
    private int quantity;
    private BigDecimal unitPrice;
    private double discountPercent;
}