-- BaseDatos.sql
-- Esquema de las dos bases (una por microservicio). En ejecución normal lo crea Flyway
-- (db/migration/V1__*.sql de cada servicio); este script es equivalente para crearlo manualmente con psql.

CREATE DATABASE customer_db;
CREATE DATABASE account_db;

-- ============================================================
-- customer-service: customer_db
-- ============================================================
\connect customer_db

CREATE TABLE person (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name           VARCHAR(100) NOT NULL,
    gender         VARCHAR(10),
    age            INTEGER,
    identification VARCHAR(20)  NOT NULL,
    address        VARCHAR(200),
    phone          VARCHAR(20),
    CONSTRAINT uk_person_identification UNIQUE (identification),
    CONSTRAINT ck_person_age CHECK (age > 0),
    CONSTRAINT ck_person_gender CHECK (gender IN ('MALE', 'FEMALE', 'OTHER'))
);

CREATE TABLE customer (
    person_id BIGINT PRIMARY KEY,
    password  VARCHAR(100) NOT NULL,
    active    BOOLEAN      NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_customer_person FOREIGN KEY (person_id) REFERENCES person (id) ON DELETE CASCADE
);

-- ============================================================
-- account-service: account_db
-- ============================================================
\connect account_db

CREATE TABLE customer_reference (
    customer_id BIGINT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    active      BOOLEAN      NOT NULL,
    updated_at  TIMESTAMPTZ  NOT NULL
);

CREATE TABLE account (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    number          VARCHAR(20)    NOT NULL,
    type            VARCHAR(10)    NOT NULL,
    initial_balance NUMERIC(15, 2) NOT NULL,
    balance         NUMERIC(15, 2) NOT NULL,
    active          BOOLEAN        NOT NULL DEFAULT TRUE,
    customer_id     BIGINT         NOT NULL,
    version         BIGINT         NOT NULL DEFAULT 0,
    CONSTRAINT uk_account_number UNIQUE (number),
    CONSTRAINT ck_account_type CHECK (type IN ('SAVINGS', 'CHECKING')),
    CONSTRAINT ck_account_initial_balance CHECK (initial_balance >= 0),
    CONSTRAINT ck_account_balance CHECK (balance >= 0),
    CONSTRAINT fk_account_customer FOREIGN KEY (customer_id) REFERENCES customer_reference (customer_id)
);

CREATE INDEX idx_account_customer ON account (customer_id);

CREATE TABLE movement (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    account_id    BIGINT         NOT NULL,
    movement_date TIMESTAMPTZ    NOT NULL,
    type          VARCHAR(10)    NOT NULL,
    amount        NUMERIC(15, 2) NOT NULL,
    balance       NUMERIC(15, 2) NOT NULL,
    reversed      BOOLEAN        NOT NULL DEFAULT FALSE,
    reversal_of   BIGINT,
    CONSTRAINT fk_movement_account FOREIGN KEY (account_id) REFERENCES account (id),
    CONSTRAINT fk_movement_reversal FOREIGN KEY (reversal_of) REFERENCES movement (id),
    CONSTRAINT uk_movement_reversal UNIQUE (reversal_of),
    CONSTRAINT ck_movement_type CHECK (type IN ('DEPOSIT', 'WITHDRAWAL')),
    CONSTRAINT ck_movement_amount CHECK (amount <> 0),
    CONSTRAINT ck_movement_balance CHECK (balance >= 0)
);

CREATE INDEX idx_movement_account_date ON movement (account_id, movement_date);