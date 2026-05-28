CREATE TABLE quotes (
    id UUID PRIMARY KEY,
    customer_name VARCHAR(255) NOT NULL,
    service_description VARCHAR(255) NOT NULL,
    amount NUMERIC(10, 2) NOT NULL,
    status VARCHAR(32) NOT NULL
);

CREATE TABLE jobs (
    id UUID PRIMARY KEY,
    quote_id UUID NOT NULL UNIQUE,
    status VARCHAR(32) NOT NULL,
    CONSTRAINT fk_jobs_quote FOREIGN KEY (quote_id) REFERENCES quotes (id)
);
