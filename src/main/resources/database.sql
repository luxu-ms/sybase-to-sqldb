-- Azure SQL Database Schema
-- Sample table for the application

-- Create users table
CREATE TABLE users (
    id INT IDENTITY(1,1) PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    firstname VARCHAR(50),
    lastname VARCHAR(50),
    email VARCHAR(100) NOT NULL,
    created_date DATETIME2 DEFAULT SYSDATETIME()
);

-- Create index on username
CREATE INDEX idx_username ON users(username);

-- Sample data
INSERT INTO users (username, firstname, lastname, email) VALUES ('john_doe', 'John', 'Doe', 'john@example.com');
INSERT INTO users (username, firstname, lastname, email) VALUES ('jane_smith', 'Jane', 'Smith', 'jane@example.com');
INSERT INTO users (username, firstname, lastname, email) VALUES ('bob_wilson', 'Bob', 'Wilson', 'bob@example.com');

-- Grant permissions (adjust as needed)
-- Azure SQL Database uses contained database users
-- CREATE USER [your_app_user] FROM EXTERNAL PROVIDER;  -- For Managed Identity
-- GRANT SELECT, INSERT, UPDATE, DELETE ON users TO [your_app_user];

-- TEXT and IMAGE Data Types - Migrated to Azure SQL Database compatible types
-- TEXT -> VARCHAR(MAX), IMAGE -> VARBINARY(MAX)
CREATE TABLE documents (
    id INT IDENTITY(1,1) PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    content VARCHAR(MAX),  -- Changed from TEXT (deprecated) to VARCHAR(MAX)
    attachment VARBINARY(MAX),  -- Changed from IMAGE (deprecated) to VARBINARY(MAX)
    created_date DATETIME2 DEFAULT SYSDATETIME()  -- Changed from DATETIME to DATETIME2
);

-- DATETIME vs DATETIME2 - Azure SQL Database recommendation
CREATE TABLE events (
    id INT IDENTITY(1,1) PRIMARY KEY,
    event_name VARCHAR(100) NOT NULL,
    event_date DATETIME2,  -- Changed from DATETIME to DATETIME2 for better precision
    small_date SMALLDATETIME,  -- Still supported in Azure SQL
    created_at DATETIME2 DEFAULT SYSDATETIME()  -- Changed from DATETIME to DATETIME2, GETDATE() to SYSDATETIME()
);
