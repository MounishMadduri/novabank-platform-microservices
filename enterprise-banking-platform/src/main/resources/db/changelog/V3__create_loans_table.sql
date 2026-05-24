CREATE TABLE loans (

                       id UUID PRIMARY KEY,

                       loan_number VARCHAR(255) NOT NULL UNIQUE,

                       customer_id UUID NOT NULL,

                       principal_amount NUMERIC(19,2) NOT NULL,

                       interest_rate NUMERIC(5,2) NOT NULL,

                       tenure_months INTEGER NOT NULL,

                       status VARCHAR(50) NOT NULL,

                       applied_at TIMESTAMP NOT NULL,

                       approved_at TIMESTAMP,

                       disbursed_at TIMESTAMP,

                       CONSTRAINT fk_loans_customer
                           FOREIGN KEY (customer_id)
                               REFERENCES customers(id)
);