CREATE TABLE employees
(
    id         INT PRIMARY KEY AUTO_INCREMENT,
    department VARCHAR(50),
    name       VARCHAR(100)   NOT NULL,
    salary     DECIMAL(10, 2) NOT NULL,
    surname    VARCHAR(100)   NOT NULL
);

-- Вставляем данные
INSERT INTO employees (id, department, name, salary, surname)
VALUES (1, 'IT', 'Zaur', 500.00, 'Tregulov'),
       (2, 'HR', 'Ivan', 600.00, 'Smirnov');