-- Write your code here:
CREATE TABLE customers
(
    id       INT AUTO_INCREMENT PRIMARY KEY,
    state    CHARACTER(255) NOT NULL,
    street   CHARACTER(255) NOT NULL,
    city     CHARACTER(255) NOT NULL,
    zip_code CHARACTER(255),
    country  CHARACTER(255) NOT NULL
);


INSERT INTO customers(id, street, city, state, zip_code, country)
VALUES (1, 'River Drive', 'Miami', 'FL', '33101', 'USA'),
       (2, 'King Street', 'Toronto	ON', 'M5H ', '1A1', 'Canada'),
       (3, 'Oxford Street', 'London', 'Greater London', 'W1D 1BS', 'UK'),
       (4, 'Independence Avenue', 'Dushanbe', 'Dushanbe', '734000', 'Testostan');


CREATE TABLE sale_addresses
(
    id       INT AUTO_INCREMENT PRIMARY KEY,
    state    CHARACTER(255) NOT NULL,
    street   CHARACTER(255) NOT NULL,
    city     CHARACTER(255) NOT NULL,
    zip_code CHARACTER(255),
    country  CHARACTER(255) NOT NULL
);

INSERT INTO sale_addresses(street, city, state, zip_code, country)
SELECT street, city, state, zip_code, country
FROM customers
WHERE country NOT LIKE '%Testostan%';
