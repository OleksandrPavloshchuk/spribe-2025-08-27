--liquibase formatted sql

--changeset opavloshchuk:3

BEGIN TRANSACTION;
INSERT INTO units(name, description, floor, rooms_count, unittype, price)
    VALUES ('name-0','from Liquibase', 10, 3, 'HOME', 123.45);
INSERT INTO units(name, description, floor, rooms_count, unittype, price)
    VALUES ('name-1','from Liquibase', 9, 2, 'APARTMENT', 200.11);
INSERT INTO units(name, description, floor, rooms_count, unittype, price)
    VALUES ('name-2','from Liquibase', 8, 1, 'FLAT', 51);
INSERT INTO units(name, description, floor, rooms_count, unittype, price)
    VALUES ('name-3','from Liquibase', 10, 3, 'HOME', 223);
INSERT INTO units(name, description, floor, rooms_count, unittype, price)
    VALUES ('name-4','from Liquibase', 1, 2, 'APARTMENT', 200.11);
INSERT INTO units(name, description, floor, rooms_count, unittype, price)
    VALUES ('name-5','from Liquibase', 2, 1, 'FLAT', 51);
INSERT INTO units(name, description, floor, rooms_count, unittype, price)
    VALUES ('name-6','from Liquibase', 10, 3, 'HOME', 223);
INSERT INTO units(name, description, floor, rooms_count, unittype, price)
    VALUES ('name-7','from Liquibase', 3, 2, 'APARTMENT', 200.11);
INSERT INTO units(name, description, floor, rooms_count, unittype, price)
    VALUES ('name-8','from Liquibase', 6, 4, 'FLAT', 52);
INSERT INTO units(name, description, floor, rooms_count, unittype, price)
VALUES ('name-9','from Liquibase', 6, 4, 'FLAT', 100);
COMMIT;
