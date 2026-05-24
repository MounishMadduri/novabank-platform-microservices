CREATE TABLE loan_disbursements (

                                    id UUID PRIMARY KEY,

                                    loan_id UUID
                                        NOT NULL,

                                    customer_id UUID
                                        NOT NULL,

                                    loan_number VARCHAR(255)
                                        NOT NULL UNIQUE,

                                    disbursed_amount NUMERIC(19,2)
                                        NOT NULL,

                                    payment_status VARCHAR(50)
                                        NOT NULL,

                                    disbursed_at TIMESTAMP
                                        NOT NULL
);