package org.example.template_architecture.domain.entity;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Quote {
    private int id;
    private String quoteNumber;
    private int leadId;
    private String customerName;
    private LocalDate quoteDate;
    private LocalDate validUntil;
    private String approvalStatus;
    private String stage;
    private BigDecimal totalAmount;
    private BigDecimal taxAmount;
    private BigDecimal discountAmount;
    private BigDecimal grandTotal;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<QuoteDetail> details;

    public void calculateTotals() {
        BigDecimal total = BigDecimal.ZERO;
        BigDecimal totalDiscount = BigDecimal.ZERO;

        if (details != null) {
            for (QuoteDetail detail : details) {
                // Tiền hàng trước chiết khấu của từng dòng
                BigDecimal lineBase = detail.getUnitPrice().multiply(BigDecimal.valueOf(detail.getQuantity()));
                // Tiền chiết khấu của từng dòng
                BigDecimal lineDiscount = lineBase.multiply(detail.getDiscountPercent().divide(BigDecimal.valueOf(100)));

                total = total.add(lineBase);
                totalDiscount = totalDiscount.add(lineDiscount);
            }
        }

        this.totalAmount = total; // Tổng tiền hàng (chưa CK, chưa thuế)
        this.discountAmount = totalDiscount; // TỔNG CHIẾT KHẤU
        this.taxAmount = (total.subtract(totalDiscount)).multiply(BigDecimal.valueOf(0.1)); // Thuế 10%
        this.grandTotal = total.subtract(totalDiscount).add(this.taxAmount); // Tổng thanh toán
    }
}