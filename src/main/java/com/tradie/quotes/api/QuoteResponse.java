package com.tradie.quotes.api;

import com.tradie.quotes.domain.Quote;
import com.tradie.quotes.domain.QuoteStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record QuoteResponse(
    UUID id,
    String customerName,
    String serviceDescription,
    BigDecimal amount,
    QuoteStatus status
) {
    static QuoteResponse from(Quote quote) {
        return new QuoteResponse(
            quote.getId(),
            quote.getCustomerName(),
            quote.getServiceDescription(),
            quote.getAmount(),
            quote.getStatus()
        );
    }
}
