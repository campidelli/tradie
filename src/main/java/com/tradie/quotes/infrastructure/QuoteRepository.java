package com.tradie.quotes.infrastructure;

import com.tradie.quotes.domain.Quote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface QuoteRepository extends JpaRepository<Quote, UUID> {
}
