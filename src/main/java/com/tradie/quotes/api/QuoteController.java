package com.tradie.quotes.api;

import com.tradie.quotes.application.QuoteApplicationService;
import com.tradie.quotes.application.SubmitQuoteCommand;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/quotes")
public class QuoteController {

    private final QuoteApplicationService quoteApplicationService;

    public QuoteController(QuoteApplicationService quoteApplicationService) {
        this.quoteApplicationService = quoteApplicationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public QuoteResponse submit(@Valid @RequestBody CreateQuoteRequest request) {
        return QuoteResponse.from(
            quoteApplicationService.submit(
                new SubmitQuoteCommand(request.customerName(), request.serviceDescription(), request.amount())
            )
        );
    }

    @GetMapping
    public List<QuoteResponse> list() {
        return quoteApplicationService.findAll().stream().map(QuoteResponse::from).toList();
    }

    @PatchMapping("/{quoteId}/accept")
    public QuoteResponse accept(@PathVariable UUID quoteId) {
        return QuoteResponse.from(quoteApplicationService.accept(quoteId));
    }
}
