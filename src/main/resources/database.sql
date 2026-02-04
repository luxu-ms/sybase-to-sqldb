-- Azure SQL Database Schema
-- Sample table for the application (migrated from Sybase ASE)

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

-- TEXT and IMAGE Data Types (migrated from Sybase ASE)
-- Old Sybase: content TEXT, attachment IMAGE
-- New Azure SQL: VARCHAR(MAX), VARBINARY(MAX)
CREATE TABLE documents (
    id INT IDENTITY PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    content VARCHAR(MAX),           -- Migrated from TEXT to VARCHAR(MAX)
    attachment VARBINARY(MAX),      -- Migrated from IMAGE to VARBINARY(MAX)
    created_date DATETIME DEFAULT GETDATE()
);

-- DATETIME vs DATETIME2 (Azure SQL Database)
-- Azure SQL Database supports both DATETIME and DATETIME2
-- DATETIME2 provides higher precision (100 nanoseconds vs 1/300 second)
CREATE TABLE events (
    id INT IDENTITY PRIMARY KEY,
    event_name VARCHAR(100) NOT NULL,
    event_date DATETIME,       -- Compatible with Azure SQL
    small_date SMALLDATETIME,  -- Compatible with Azure SQL
    created_at DATETIME DEFAULT GETDATE()
);