USE student_db;

CREATE TABLE IF NOT EXISTS students (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50)  NOT NULL,
    last_name  VARCHAR(50)  NOT NULL,
    email      VARCHAR(100) NOT NULL,
    age        INT
);

INSERT INTO students (first_name, last_name, email, age)
VALUES 
    ('Ali',  'Hassan', 'ali@gmail.com',  20),
    ('Sara', 'Benali', 'sara@gmail.com', 22);