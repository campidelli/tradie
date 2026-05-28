package com.tradie.jobs.infrastructure;

import com.tradie.jobs.domain.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JobRepository extends JpaRepository<Job, UUID> {
    boolean existsByQuoteId(UUID quoteId);
}
