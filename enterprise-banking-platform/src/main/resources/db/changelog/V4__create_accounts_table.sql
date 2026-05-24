CREATE TABLE accounts (

                          id UUID PRIMARY KEY,

                          account_number VARCHAR(255) NOT NULL UNIQUE,

                          customer_id UUID NOT NULL UNIQUE,

                          available_balance NUMERIC(19,2) NOT NULL,

                          ledger_balance NUMERIC(19,2) NOT NULL,

                          active BOOLEAN NOT NULL,

                          created_at TIMESTAMP NOT NULL,

                          CONSTRAINT fk_accounts_customer
                              FOREIGN KEY (customer_id)
                                  REFERENCES customers(id)
);