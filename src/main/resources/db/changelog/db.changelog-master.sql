--liquibase formatted sql

--changeset opavloshchuk:1
CREATE TABLE users (
                       name varchar(64) NOT NULL,
                       PRIMARY KEY (name)
);