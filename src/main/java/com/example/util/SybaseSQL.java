package com.example.util;

/**
 * Sybase SQL statements for migration scenarios
 */
public class SybaseSQL {
    
    // Scenario 1: Identity/Auto-Increment Columns
    public static final String CREATE_TABLE_WITH_IDENTITY = 
        "CREATE TABLE users (" +
        "    id INT IDENTITY PRIMARY KEY," +
        "    username VARCHAR(50) NOT NULL," +
        "    email VARCHAR(100) NOT NULL," +
        "    created_date DATETIME DEFAULT GETDATE()" +
        ")";
    
    // Scenario 2: Date Functions - GETDATE()
    public static final String SELECT_CURRENT_DATE = 
        "SELECT GETDATE() as current_date";
    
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
    
    // Scenario 6: Stored Procedure with Output Parameter
    public static final String CREATE_PROCEDURE_WITH_OUTPUT = 
        "CREATE PROCEDURE get_user_count " +
        "    @count INT OUTPUT " +
        "AS " +
        "BEGIN " +
        "    SELECT @count = COUNT(*) FROM users " +
        "END";
    
    // Scenario 7: Temporary Tables
    public static final String CREATE_TEMP_TABLE = 
        "CREATE TABLE #temp_users (" +
        "    id INT," +
        "    username VARCHAR(50)," +
        "    email VARCHAR(100)" +
        "); " +
        "INSERT INTO #temp_users SELECT id, username, email FROM users WHERE created_date > DATEADD(day, -30, GETDATE())";
    
    // Scenario 8: Transaction with Error Handling
    public static final String TRANSACTION_WITH_ERROR_CHECK = 
        "BEGIN TRANSACTION " +
        "    UPDATE users SET email = 'updated@email.com' WHERE id = 1 " +
        "    IF @@ERROR <> 0 " +
        "        ROLLBACK TRANSACTION " +
        "    ELSE " +
        "        COMMIT TRANSACTION";
    
    // Scenario 9: Data Type Conversion
    public static final String CONVERT_DATA_TYPES = 
        "SELECT " +
        "    CONVERT(VARCHAR(10), id) as id_string, " +
        "    CONVERT(VARCHAR(20), created_date, 120) as date_string " +
        "FROM users";
    
    // Scenario 10: Pagination with TOP START AT (Sybase ASE 16.0+)
    public static final String SELECT_WITH_PAGINATION = 
        "SELECT TOP 10 START AT 21 " +
        "    id, username, email, created_date " +
        "FROM users " +
        "ORDER BY id";
}
