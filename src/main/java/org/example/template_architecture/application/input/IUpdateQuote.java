package org.example.template_architecture.application.input;

import org.example.template_architecture.application.dto.QuoteRequest;
import org.example.template_architecture.application.dto.QuoteResponse;

public interface IUpdateQuote {
    QuoteResponse execute(Integer id, QuoteRequest request);
}