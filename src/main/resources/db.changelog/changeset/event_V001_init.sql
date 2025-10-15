CREATE TABLE events (
    id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    name VARCHAR(255),
    title VARCHAR(255) NOT NULL,
    description VARCHAR(255),
    startsAt TIMESTAMP,
    location VARCHAR(255),
    ownerEmail VARCHAR(255) NOT NULL
);