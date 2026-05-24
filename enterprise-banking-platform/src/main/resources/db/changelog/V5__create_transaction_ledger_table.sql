CREATE TABLE transaction_ledger (

                                    id UUID PRIMARY KEY,

                                    transaction_reference VARCHAR(255)
                                                    NOT NULL UNIQUE,

                                    account_id UUID NOT NULL,

                                    transaction_type VARCHAR(50)
                                                    NOT NULL,

                                    transaction_source VARCHAR(50)
                                                    NOT NULL,

                                    amount NUMERIC(19,2)
                                                    NOT NULL,

                                    balance_after_transaction NUMERIC(19,2)
                                                    NOT NULL,

                                    transaction_time TIMESTAMP
                                                    NOT NULL,

                                    remarks VARCHAR(500)
                                                    NOT NULL,

                                    CONSTRAINT fk_transaction_account
                                        FOREIGN KEY (account_id)
                                            REFERENCES accounts(id)
);