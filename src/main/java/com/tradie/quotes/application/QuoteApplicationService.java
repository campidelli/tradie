package com.tradie.quotes.application;

import com.tradie.quotes.QuoteAcceptedEvent;
import com.tradie.quotes.domain.Quote;
import com.tradie.quotes.infrastructure.QuoteRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class QuoteApplicationService {

    private final QuoteRepository quoteRepository;
    private final ApplicationEventPublisher eventPublisher;

    public QuoteApplicationService(QuoteRepository quoteRepository, ApplicationEventPublisher eventPublisher) {
        this.quoteRepository = quoteRepository;
        this.eventPublisher = eventPublisher;
    }

    public Quote submit(SubmitQuoteCommand command) {
        Quote quote = new Quote(
            UUID.randomUUID(),
            command.customerName(),
            command.serviceDescription(),
            command.amount()
        );
        return quoteRepository.save(quote);
    }

    @Transactional(readOnly = true)
    public List<Quote> findAll() {
        return quoteRepository.findAll();
    }

    public Quote accept(UUID quoteId) {
        Quote quote = quoteRepository.findById(quoteId).orElseThrow(() -> new QuoteNotFoundException(quoteId));
        quote.accept();

        eventPublisher.publishEvent(
            new QuoteAcceptedEvent(
                quote.getId(),
                quote.getCustomerName(),
                quote.getServiceDescription(),
                quote.getAmount()
            )
        );

        return quote;
    }
}
