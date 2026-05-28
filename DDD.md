# Service Provider Platform — DDD Overview

## 1. Domain Overview

This system models a **service provider platform** where contractors manage:

* Quotes
* Jobs (work execution)
* Scheduling (visits)
* Invoicing
* Payments
* Notifications

The core business flow is:

> Quote → Acceptance → Job Execution → Visit Scheduling → Invoice → Payment

---

## 2. Core Domain

The **core domain** represents the business value of the system:

* Quote management
* Job lifecycle management
* Scheduling of visits
* Invoice generation and tracking

---

## 3. Supporting Domains

These support the core workflows:

* Notifications (email/SMS/in-app)
* User management (customers, contractors)
* File/document handling (attachments, invoices)

---

## 4. Bounded Contexts

The system is divided into the following bounded contexts:

* `identity`
* `quotes`
* `jobs`
* `scheduling`
* `invoicing`
* `payments`
* `notifications`

Each context owns its own domain model and business rules.

---

## 5. Aggregates

### Quote (Aggregate Root)

Represents a contractor’s offer for a requested service.

**States:**

* REQUESTED
* QUOTED
* ACCEPTED
* REJECTED
* EXPIRED

**Rules:**

* Only contractors can submit quotes
* Only one quote can be accepted per request
* Quotes can expire

---

### Job (Aggregate Root)

Represents a confirmed service agreement in execution.

**States:**

* SCHEDULED
* IN_PROGRESS
* COMPLETED
* CANCELLED

**Rules:**

* Created from an accepted quote
* Cannot be completed without completion of required visits

---

### Visit (Aggregate Root)

Represents a scheduled appointment for work execution.

**Rules:**

* Must belong to a Job
* Cannot overlap contractor availability
* Can be rescheduled

---

### Invoice (Aggregate Root)

Represents billing for completed work.

**States:**

* DRAFT
* ISSUED
* PAID
* OVERDUE

**Rules:**

* Generated after job completion
* Must reference a job

---

## 6. Domain Events

Key business events:

* `QuoteSubmittedEvent`
* `QuoteAcceptedEvent`
* `JobCreatedEvent`
* `VisitScheduledEvent`
* `JobCompletedEvent`
* `InvoiceIssuedEvent`
* `PaymentReceivedEvent`

Events are used to decouple workflows across bounded contexts.

---

## 7. Use Cases (Application Layer)

### Quotes

* SubmitQuote
* AcceptQuote
* RejectQuote
* ExpireQuote

### Jobs

* CreateJobFromQuote
* StartJob
* CompleteJob
* CancelJob

### Scheduling

* ScheduleVisit
* RescheduleVisit

### Invoicing

* GenerateInvoice
* IssueInvoice
* MarkInvoiceAsPaid

---

## 8. Design Principles

* Business logic lives in the domain layer
* Aggregates enforce invariants
* Communication between contexts uses domain events
* Avoid direct cross-context data manipulation
* Prefer explicit use cases over “fat services”

---

## 9. Architecture Style

This project follows a **Modular Monolith with DDD principles**, designed to be easily splittable into microservices in the future.

Each bounded context contains:

* `domain`
* `application`
* `infrastructure`
* `api`

---

## 10. Goal

The goal of this architecture is to:

* Reflect real-world business workflows
* Maintain clear domain boundaries
* Enable future scalability (microservices if needed)
* Keep the system maintainable and testable
