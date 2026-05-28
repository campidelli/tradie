package com.tradie.quotes.application;

import java.math.BigDecimal;

public record SubmitQuoteCommand(String customerName, String serviceDescription, BigDecimal amount) {
}
