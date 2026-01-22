-- Sybase Database Schema
-- Sample table for the application

-- Create users table
CREATE TABLE users (
    id INT IDENTITY PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL,
    created_date DATETIME DEFAULT GETDATE()
);

-- Create index on username
CREATE INDEX idx_username ON users(username);

-- Sample data
INSERT INTO users (username, email) VALUES ('john_doe', 'john@example.com');
INSERT INTO users (username, email) VALUES ('jane_smith', 'jane@example.com');
INSERT INTO users (username, email) VALUES ('bob_wilson', 'bob@example.com');

-- Grant permissions (adjust as needed)
-- GRANT SELECT, INSERT, UPDATE, DELETE ON users TO your_username;
