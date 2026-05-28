package com.tradie.jobs.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "jobs")
public class Job {

    @Id
    private UUID id;

    @Column(nullable = false, unique = true)
    private UUID quoteId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobStatus status;

    protected Job() {
    }

    public Job(UUID id, UUID quoteId) {
        this.id = id;
        this.quoteId = quoteId;
        this.status = JobStatus.SCHEDULED;
    }

    public UUID getId() {
        return id;
    }

    public UUID getQuoteId() {
        return quoteId;
    }

    public JobStatus getStatus() {
        return status;
    }
}
