package org.example.template_architecture.application.mapper;

import org.example.template_architecture.application.dto.QuoteItemResponse;
import org.example.template_architecture.application.dto.QuoteRequest;
import org.example.template_architecture.application.dto.QuoteResponse;
import org.example.template_architecture.domain.entity.Quote;
import org.example.template_architecture.domain.entity.QuoteDetail; // Giả sử bạn đã có class này
import org.example.template_architecture.infrastructure.persistence.QuoteDbEntity;
import org.example.template_architecture.infrastructure.persistence.QuoteDetailDbEntity;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;
import java.util.ArrayList;

@Component
public class QuoteMapper {

    public Quote toEntity(QuoteRequest request) {
        if (request == null) return null;
        Quote quote = new Quote();
        quote.setQuoteNumber(request.getQuoteNumber());
        quote.setLeadId(request.getLeadId());
        quote.setQuoteDate(request.getQuoteDate());
        quote.setValidUntil(request.getValidUntil());
        quote.setTotalAmount(request.getTotalAmount());
        quote.setTaxAmount(request.getTaxAmount());
        quote.setDiscountAmount(request.getDiscountAmount());
        quote.setStage(request.getStage());
        quote.setApprovalStatus(request.getApprovalStatus());

        // BỔ SUNG: Map danh sách sản phẩm từ Request sang Domain
        if (request.getItems() != null) {
            quote.setDetails(request.getItems().stream().map(item -> {
                QuoteDetail detail = new QuoteDetail();
                detail.setProductId(item.getProductId());
                detail.setQuantity(item.getQuantity());
                detail.setUnitPrice(item.getUnitPrice());
                detail.setDiscountPercent(item.getDiscountPercent());
                return detail;
            }).collect(Collectors.toList()));
        }
        return quote;
    }

    public Quote toDomain(QuoteDbEntity dbEntity) {
        if (dbEntity == null) return null;
        Quote quote = new Quote();
        quote.setId(dbEntity.getId());
        quote.setQuoteNumber(dbEntity.getQuoteNumber());
        quote.setLeadId(dbEntity.getLeadId());
        quote.setQuoteDate(dbEntity.getQuoteDate());
        quote.setValidUntil(dbEntity.getValidUntil());
        quote.setApprovalStatus(dbEntity.getApprovalStatus());
        quote.setStage(dbEntity.getStage());
        quote.setTotalAmount(dbEntity.getTotalAmount());
        quote.setTaxAmount(dbEntity.getTaxAmount());
        quote.setDiscountAmount(dbEntity.getDiscountAmount());
        quote.setGrandTotal(dbEntity.getGrandTotal());
        quote.setCreatedAt(dbEntity.getCreatedAt());
        if (dbEntity.getDetails() != null) {
            quote.setDetails(dbEntity.getDetails().stream().map(d -> {
                QuoteDetail detail = new QuoteDetail();
                detail.setId(d.getId());
                detail.setProductId(d.getProductId());
                detail.setQuantity(d.getQuantity());
                detail.setUnitPrice(d.getUnitPrice());
                detail.setDiscountPercent(d.getDiscountPercent());
                return detail;
            }).collect(Collectors.toList()));
        }
        return quote;
    }

    public QuoteResponse toResponse(Quote quote) {
        if (quote == null) return null;
        QuoteResponse response = new QuoteResponse();
        response.setId(quote.getId());
        response.setLeadId(quote.getLeadId());
        response.setQuoteNumber(quote.getQuoteNumber());
        response.setQuoteDate(quote.getQuoteDate());
        response.setValidUntil(quote.getValidUntil());
        response.setApprovalStatus(quote.getApprovalStatus());
        response.setStage(quote.getStage());
        response.setGrandTotal(quote.getGrandTotal());
        response.setCreatedAt(quote.getCreatedAt());
        response.setCustomerName(quote.getCustomerName());
        if (quote.getDetails() != null) {
            response.setItems(quote.getDetails().stream().map(d -> {
                QuoteItemResponse item = new QuoteItemResponse();
                item.setProductId(d.getProductId());
                item.setQuantity(d.getQuantity());
                item.setUnitPrice(d.getUnitPrice());
                item.setDiscountPercent(d.getDiscountPercent().doubleValue());
                return item;
            }).collect(Collectors.toList()));
        }
        return response;
    }

    public QuoteDbEntity toDbEntity(Quote quote) {
        if (quote == null) return null;
        QuoteDbEntity dbEntity = new QuoteDbEntity();
        // Giữ nguyên các dòng cũ của bạn
        dbEntity.setId(quote.getId());
        dbEntity.setQuoteNumber(quote.getQuoteNumber());
        dbEntity.setLeadId(quote.getLeadId());
        dbEntity.setQuoteDate(quote.getQuoteDate());
        dbEntity.setValidUntil(quote.getValidUntil());
        dbEntity.setApprovalStatus(quote.getApprovalStatus());
        dbEntity.setStage(quote.getStage());
        dbEntity.setTotalAmount(quote.getTotalAmount());
        dbEntity.setTaxAmount(quote.getTaxAmount());
        dbEntity.setDiscountAmount(quote.getDiscountAmount());
        dbEntity.setGrandTotal(quote.getGrandTotal());
        if (quote.getDetails() != null) {
            dbEntity.setDetails(quote.getDetails().stream().map(d -> {
                QuoteDetailDbEntity detailDb = new QuoteDetailDbEntity();
                detailDb.setProductId(d.getProductId());
                detailDb.setQuantity(d.getQuantity());
                detailDb.setUnitPrice(d.getUnitPrice());
                detailDb.setDiscountPercent(d.getDiscountPercent());
                // Thiết lập quan hệ ngược lại để Hibernate lấy được quote_id
                detailDb.setQuote(dbEntity);
                return detailDb;
            }).collect(Collectors.toList()));
        }
        return dbEntity;
    }
}