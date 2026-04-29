package org.example.template_architecture.application.input;
import org.springframework.data.domain.Pageable;
import org.example.template_architecture.application.dto.PageResponse;
import org.example.template_architecture.application.dto.QuoteResponse;
import org.example.template_architecture.application.dto.QuoteResponse;
import java.util.List;

public interface IGetAllQuotes {
    PageResponse<QuoteResponse> execute(Pageable pageable, String keyword);
}