package org.example.template_architecture.domain.entity;

import lombok.*;
import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class QuoteDetail {
    private int id;
    private int quoteId;
    private int productId;
    private int quantity;
    private BigDecimal unitPrice;
    private BigDecimal discountPercent;
    private BigDecimal taxRate;
    private BigDecimal lineTotal;

    public BigDecimal calculateLineTotal() {
        // line_total = quantity * unit_price * (1 - discount/100)
        BigDecimal base = unitPrice.multiply(BigDecimal.valueOf(quantity));
        BigDecimal discountFactor = BigDecimal.ONE.subtract(discountPercent.divide(BigDecimal.valueOf(100)));
        return base.multiply(discountFactor);
    }
}