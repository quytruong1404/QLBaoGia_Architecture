package org.example.template_architecture.application.input;

import org.example.template_architecture.domain.entity.Quote;

public interface IGetQuote {
    Quote execute(int id);
}