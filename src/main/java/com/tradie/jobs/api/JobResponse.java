package com.tradie.jobs.api;

import com.tradie.jobs.domain.Job;
import com.tradie.jobs.domain.JobStatus;

import java.util.UUID;

public record JobResponse(UUID id, UUID quoteId, JobStatus status) {

    static JobResponse from(Job job) {
        return new JobResponse(job.getId(), job.getQuoteId(), job.getStatus());
    }
}
