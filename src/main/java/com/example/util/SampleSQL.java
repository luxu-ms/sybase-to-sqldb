package com.example.util;

/**
 * Azure SQL Database SQL statements for migration scenarios
 */
public class SampleSQL {
    
    // Scenario 1: Identity/Auto-Increment Columns
    public static final String CREATE_TABLE_WITH_IDENTITY = 
        "CREATE TABLE users (" +
        "    id INT IDENTITY PRIMARY KEY," +
        "    username VARCHAR(50) NOT NULL," +
        "    email VARCHAR(100) NOT NULL," +
        "    created_date DATETIME DEFAULT GETDATE()" +
        ")";
    
    // Scenario 2: TEXT and IMAGE Data Types (Azure SQL Database uses VARCHAR(MAX) and VARBINARY(MAX))
    public static final String CREATE_TABLE_WITH_TEXT = 
        "CREATE TABLE documents (" +
        "    id INT IDENTITY PRIMARY KEY," +
        "    title VARCHAR(200) NOT NULL," +
        "    content VARCHAR(MAX)," +  // Changed from TEXT to VARCHAR(MAX)
        "    attachment VARBINARY(MAX)," +  // Changed from IMAGE to VARBINARY(MAX)
        "    created_date DATETIME DEFAULT GETDATE()" +
        ")";
    
    // Scenario 3: String Concatenation
    public static final String CONCAT_COLUMNS = 
        "SELECT id, firstname + ' ' + lastname as displayname, username, email, created_date FROM users";
    
    // Scenario 4: TOP N (Azure SQL Database - removed SET ROWCOUNT, using TOP directly)
    public static final String SELECT_TOP_WITH_ROWCOUNT = 
        "SELECT TOP 10 * FROM users ORDER BY id";  // Replaced SET ROWCOUNT with TOP clause
    
    // Scenario 5: ISNULL Function
    public static final String SELECT_WITH_ISNULL = 
        "SELECT id, username, ISNULL(email, 'no-email@example.com') as email FROM users";
    
    // Scenario 6: DATETIME vs DATETIME2 (Azure SQL Database)
    public static final String CREATE_TABLE_WITH_DATETIME = 
        "CREATE TABLE events (" +
        "    id INT IDENTITY PRIMARY KEY," +
        "    event_name VARCHAR(100) NOT NULL," +
        "    event_date DATETIME," +  // Azure SQL DATETIME - 3.33ms precision
        "    small_date SMALLDATETIME," +  // 1 minute precision
        "    created_at DATETIME DEFAULT GETDATE()" +
        ")";
    
    // Scenario 7: Get Last Identity Value (Azure SQL Database - use SCOPE_IDENTITY() instead of @@IDENTITY)
    public static final String INSERT_AND_GET_IDENTITY = 
        "INSERT INTO users (username, email) VALUES ('newuser', 'newuser@example.com'); " +
        "SELECT SCOPE_IDENTITY() as last_id";  // Changed from @@IDENTITY to SCOPE_IDENTITY() for safer identity retrieval
    
    // Scenario 8: Transaction with Error Handling (Azure SQL Database - use TRY...CATCH instead of @@ERROR)
    public static final String TRANSACTION_WITH_ERROR_CHECK = 
        "BEGIN TRY " +
        "    BEGIN TRANSACTION " +
        "        UPDATE users SET email = 'updated@email.com' WHERE id = 1 " +
        "    COMMIT TRANSACTION " +
        "END TRY " +
        "BEGIN CATCH " +
        "    ROLLBACK TRANSACTION " +
        "    THROW " +  // Re-throw the error for handling at application level
        "END CATCH";
    
    // Scenario 9: Stored Procedure with Error Handling (Azure SQL Database - use TRY...CATCH)
    public static final String CREATE_PROCEDURE_WITH_ERROR = 
        "CREATE PROCEDURE update_user_email " +
        "    @user_id INT, " +
        "    @new_email VARCHAR(100) " +
        "AS " +
        "BEGIN " +
        "    BEGIN TRY " +
        "        UPDATE users SET email = @new_email WHERE id = @user_id " +
        "        RETURN 0 " +
        "    END TRY " +
        "    BEGIN CATCH " +
        "        RETURN -1 " +
        "    END CATCH " +
        "END";
    
    // Scenario 10: Pagination (Azure SQL Database - use OFFSET-FETCH instead of TOP START AT)
    public static final String SELECT_WITH_PAGINATION = 
        "SELECT id, username, email, created_date " +
        "FROM users " +
        "ORDER BY id " +
        "OFFSET 20 ROWS " +  // Skip first 20 rows
        "FETCH NEXT 10 ROWS ONLY";  // Fetch next 10 rows (equivalent to TOP 10 START AT 21)
}
