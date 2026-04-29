package org.example.template_architecture.infrastructure.config;

import org.example.template_architecture.application.input.IDeleteQuote;
import org.example.template_architecture.application.input.IUpdateQuote;
import org.example.template_architecture.application.interactor.CreateQuoteImpl;
import org.example.template_architecture.application.interactor.DeleteQuoteImpl;
import org.example.template_architecture.application.interactor.GetAllQuotesImpl;
import org.example.template_architecture.application.input.ICreateQuote;
import org.example.template_architecture.application.input.IGetAllQuotes;
import org.example.template_architecture.application.interactor.UpdateQuoteImpl;
import org.example.template_architecture.application.mapper.QuoteMapper;
import org.example.template_architecture.domain.repository.QuoteRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QuoteBeanConfig {

    @Bean
    public ICreateQuote createQuoteUseCase(QuoteRepository quoteRepository, QuoteMapper quoteMapper) {
        return new CreateQuoteImpl(quoteRepository, quoteMapper);
    }

    @Bean
    public IGetAllQuotes getAllQuotesUseCase(QuoteRepository quoteRepository, QuoteMapper quoteMapper) {
        return new GetAllQuotesImpl(quoteRepository, quoteMapper);
    }
    @Bean
    public IDeleteQuote deleteQuoteUseCase(QuoteRepository quoteRepository) {
        // Đăng ký Use Case xóa vào hệ thống
        return new DeleteQuoteImpl(quoteRepository);
    }
    @Bean
    public IUpdateQuote updateQuoteUseCase(QuoteRepository quoteRepository, QuoteMapper quoteMapper) {
        return new UpdateQuoteImpl(quoteRepository, quoteMapper);
    }
}