package com.tradie.quotes;

import java.math.BigDecimal;
import java.util.UUID;

public record QuoteAcceptedEvent(UUID quoteId, String customerName, String serviceDescription, BigDecimal amount) {
}