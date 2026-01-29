package com.example.util;

/**
 * Sybase SQL statements for migration scenarios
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
    
    // Scenario 2: TEXT and IMAGE Data Types (Sybase ASE)
    public static final String CREATE_TABLE_WITH_TEXT = 
        "CREATE TABLE documents (" +
        "    id INT IDENTITY PRIMARY KEY," +
        "    title VARCHAR(200) NOT NULL," +
        "    content TEXT," +
        "    attachment IMAGE," +
        "    created_date DATETIME DEFAULT GETDATE()" +
        ")";
    
    // Scenario 3: String Concatenation
    public static final String CONCAT_COLUMNS = 
        "SELECT id, firstname + ' ' + lastname as displayname, username, email, created_date FROM users";
    
    // Scenario 4: TOP N with ROWCOUNT
    public static final String SELECT_TOP_WITH_ROWCOUNT = 
        "SET ROWCOUNT 10; " +
        "SELECT * FROM users ORDER BY id; " +
        "SET ROWCOUNT 0";
    
    // Scenario 5: ISNULL Function
    public static final String SELECT_WITH_ISNULL = 
        "SELECT id, username, ISNULL(email, 'no-email@example.com') as email FROM users";
    
    // Scenario 6: DATETIME vs DATETIME2 (Sybase ASE)
    public static final String CREATE_TABLE_WITH_DATETIME = 
        "CREATE TABLE events (" +
        "    id INT IDENTITY PRIMARY KEY," +
        "    event_name VARCHAR(100) NOT NULL," +
        "    event_date DATETIME," +  // Sybase DATETIME - 1/300 second precision
        "    small_date SMALLDATETIME," +  // 1 minute precision
        "    created_at DATETIME DEFAULT GETDATE()" +
        ")";
    
    // Scenario 7: Get Last Identity Value (Sybase ASE)
    public static final String INSERT_AND_GET_IDENTITY = 
        "INSERT INTO users (username, email) VALUES ('newuser', 'newuser@example.com'); " +
        "SELECT @@IDENTITY as last_id";  // Sybase uses @@IDENTITY; Azure SQL has SCOPE_IDENTITY() which is safer
    
    // Scenario 8: Transaction with Error Handling
    public static final String TRANSACTION_WITH_ERROR_CHECK = 
        "BEGIN TRANSACTION " +
        "    UPDATE users SET email = 'updated@email.com' WHERE id = 1 " +
        "    IF @@ERROR <> 0 " +
        "        ROLLBACK TRANSACTION " +
        "    ELSE " +
        "        COMMIT TRANSACTION";
    
    // Scenario 9: Stored Procedure with Error Handling (Sybase ASE)
    public static final String CREATE_PROCEDURE_WITH_ERROR = 
        "CREATE PROCEDURE update_user_email " +
        "    @user_id INT, " +
        "    @new_email VARCHAR(100) " +
        "AS " +
        "BEGIN " +
        "    UPDATE users SET email = @new_email WHERE id = @user_id " +
        "    IF @@ERROR <> 0 " +  // Sybase error handling; Azure SQL recommends TRY...CATCH
        "        RETURN -1 " +
        "    RETURN 0 " +
        "END";
    
    // Scenario 10: Pagination with TOP START AT (Sybase ASE 16.0+)
    public static final String SELECT_WITH_PAGINATION = 
        "SELECT TOP 10 START AT 21 " +
        "    id, username, email, created_date " +
        "FROM users " +
        "ORDER BY id";
}
