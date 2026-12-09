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