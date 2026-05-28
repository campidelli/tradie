package com.tradie.jobs.application;

import com.tradie.jobs.domain.Job;
import com.tradie.jobs.infrastructure.JobRepository;
import com.tradie.quotes.QuoteAcceptedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class JobApplicationService {

    private final JobRepository jobRepository;

    public JobApplicationService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Transactional(readOnly = true)
    public List<Job> findAll() {
        return jobRepository.findAll();
    }

    @EventListener
    public void onQuoteAccepted(QuoteAcceptedEvent event) {
        if (jobRepository.existsByQuoteId(event.quoteId())) {
            return;
        }

        jobRepository.save(new Job(UUID.randomUUID(), event.quoteId()));
    }
}
