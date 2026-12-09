CREATE TABLE tb_payments (
    id SERIAL PRIMARY KEY,
    description VARCHAR(255) NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    tax DECIMAL(10, 2) NOT NULL,
    total_amount DECIMAL(10, 2) NOT NULL,
    status VARCHAR(20) NOT NULL,
    idempotency_key VARCHAR(255) UNIQUE NOT NULL
);

CREATE TABLE tb_accounts (
    id SERIAL PRIMARY KEY,
    tradingName VARCHAR(100) UNIQUE NOT NULL,
    ownerName VARCHAR(100) NOT NULL,
    ispb VARCHAR(20) NOT NULL,
    tax DECIMAL(10, 2) NOT NULL
);
