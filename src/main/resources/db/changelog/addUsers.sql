--liquibase formatted sql

--changeset opavloshchuk:2

BEGIN TRANSACTION;
INSERT INTO users(name) VALUES ('John Dow');
INSERT INTO users(name) VALUES ('Mary Sue');
COMMIT;
