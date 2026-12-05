-- Write your code here:
CREATE TABLE users(
     user_id  INT AUTO_INCREMENT,
     first_name VARCHAR(255),
     last_name VARCHAR(255),
     date DATE DEFAULT  CURRENT_DATE(),
     weight FLOAT(10),
    PRIMARY KEY(user_id));