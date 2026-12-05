-- Write your code here:
CREATE TABLE car(id INT AUTO_INCREMENT PRIMARY KEY,
                 brand CHARACTER(255) NOT NULL ,
                 model CHARACTER(255) NOT NULL,
                 year INT NOT NULL,
                 engine CHARACTER(255) NOT NULL,
                 consumption DOUBLE NOT NULL);

INSERT INTO car( brand,	model,	year,	engine,	consumption)
    VALUES ('Lexus',	'IS',	2017,	'petrol',	7.5),
           ('Volvo',	'XC90',	2019,	'diesel',	8.5),
           ('Volkswagen',	'Golf	',2020,	'petrol',	8),
           ('Toyota',	'Corolla',	2015,	'petrol',	10),
           ('BMW',	'5',	2005,	'petrol',	15.5),
           ('Ford',	'Transit',	2010,	'diesel',	9);
