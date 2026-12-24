
CREATE TABLE books (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       title VARCHAR(100) NOT NULL,
                       author VARCHAR(100) NOT NULL,
                       category VARCHAR(50) NOT NULL,
                       quantity INT NOT NULL,
                       isbn VARCHAR(20) NOT NULL UNIQUE
);
