-- Azure SQL Database Schema
-- Sample table for the application

-- Create users table
CREATE TABLE users (
    id INT IDENTITY PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    firstname VARCHAR(50),
    lastname VARCHAR(50),
    email VARCHAR(100) NOT NULL,
    created_date DATETIME DEFAULT GETDATE()
);

-- Create index on username
CREATE INDEX idx_username ON users(username);

-- Sample data
INSERT INTO users (username, firstname, lastname, email) VALUES ('john_doe', 'John', 'Doe', 'john@example.com');
INSERT INTO users (username, firstname, lastname, email) VALUES ('jane_smith', 'Jane', 'Smith', 'jane@example.com');
INSERT INTO users (username, firstname, lastname, email) VALUES ('bob_wilson', 'Bob', 'Wilson', 'bob@example.com');

-- Grant permissions (adjust as needed)
-- GRANT SELECT, INSERT, UPDATE, DELETE ON users TO your_username;
