CREATE TABLE customer_feedbacks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL,
    comments TEXT NOT NULL,
    rating INT NOT NULL,
    status VARCHAR(50) NOT NULL,
    created_at DATETIME NOT NULL
);