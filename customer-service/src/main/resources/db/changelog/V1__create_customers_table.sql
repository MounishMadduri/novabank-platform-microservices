CREATE TABLE customers (

                           id UUID PRIMARY KEY,

                           customer_number VARCHAR(255)
                               NOT NULL UNIQUE,

                           first_name VARCHAR(255)
                               NOT NULL,

                           last_name VARCHAR(255)
                               NOT NULL,

                           national_id VARCHAR(255)
                               NOT NULL UNIQUE,

                           date_of_birth DATE
                               NOT NULL,

                           email VARCHAR(255)
                               NOT NULL UNIQUE,

                           mobile_number VARCHAR(255)
                               NOT NULL UNIQUE,

                           customer_status VARCHAR(50)
                               NOT NULL,

                           kyc_status VARCHAR(50)
                               NOT NULL,

                           created_at TIMESTAMP
                               NOT NULL,

                           updated_at TIMESTAMP
                               NOT NULL,

                           version BIGINT
                               NOT NULL
);