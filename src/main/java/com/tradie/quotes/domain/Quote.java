package com.tradie.quotes.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "quotes")
public class Quote {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String customerName;

    @Column(nullable = false)
    private String serviceDescription;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuoteStatus status;

    protected Quote() {
    }

    public Quote(UUID id, String customerName, String serviceDescription, BigDecimal amount) {
        this.id = id;
        this.customerName = customerName;
        this.serviceDescription = serviceDescription;
        this.amount = amount;
        this.status = QuoteStatus.REQUESTED;
    }

    public void accept() {
        this.status = QuoteStatus.ACCEPTED;
    }

    public UUID getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getServiceDescription() {
        return serviceDescription;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public QuoteStatus getStatus() {
        return status;
    }
}
