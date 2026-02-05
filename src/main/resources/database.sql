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

-- Grant permissions (adjust as needed for Azure SQL Database)
-- GRANT SELECT, INSERT, UPDATE, DELETE ON users TO your_username;

-- VARCHAR(MAX) and VARBINARY(MAX) Data Types (Azure SQL Database)
-- Note: TEXT and IMAGE are deprecated; use VARCHAR(MAX) and VARBINARY(MAX) instead
CREATE TABLE documents (
    id INT IDENTITY PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    content VARCHAR(MAX),  -- Replaces TEXT
    attachment VARBINARY(MAX),  -- Replaces IMAGE
    created_date DATETIME DEFAULT GETDATE()
);

-- DATETIME and DATETIME2 (Azure SQL Database)
-- Note: DATETIME2 offers better precision (100 nanoseconds) than DATETIME (1/300 second)
CREATE TABLE events (
    id INT IDENTITY PRIMARY KEY,
    event_name VARCHAR(100) NOT NULL,
    event_date DATETIME,  -- Compatible with Azure SQL Database
    small_date SMALLDATETIME,  -- Compatible (1 minute precision)
    created_at DATETIME DEFAULT GETDATE()
);