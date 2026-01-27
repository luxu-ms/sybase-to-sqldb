package com.example.util;

/**
 * Azure SQL Database SQL statements (migrated from Sybase ASE)
 * Compatible with T-SQL syntax used in Azure SQL Database
 */
public class AzureSQL {
    
    // Scenario 1: Identity/Auto-Increment Columns
    // Azure SQL Database supports IDENTITY syntax (same as Sybase)
    public static final String CREATE_TABLE_WITH_IDENTITY = 
        "CREATE TABLE users (" +
        "    id INT IDENTITY(1,1) PRIMARY KEY," +
        "    username VARCHAR(50) NOT NULL," +
        "    email VARCHAR(100) NOT NULL," +
        "    created_date DATETIME DEFAULT GETDATE()" +
        ")";
    
    // Scenario 2: Date Functions - GETDATE()
    // Azure SQL Database supports GETDATE() (same as Sybase)
    public static final String SELECT_CURRENT_DATE = 
        "SELECT GETDATE() as current_date";
    
    // Scenario 3: String Concatenation
    // Azure SQL Database supports + operator for concatenation (same as Sybase)
    public static final String CONCAT_COLUMNS = 
        "SELECT id, firstname + ' ' + lastname as displayname, username, email, created_date FROM users";
    
    // Scenario 4: TOP N with ROWCOUNT
    // Converted to use TOP clause directly (preferred in Azure SQL Database)
    public static final String SELECT_TOP_WITH_ROWCOUNT = 
        "SELECT TOP 10 * FROM users ORDER BY id";
    
    // Scenario 5: ISNULL Function
    // Azure SQL Database supports ISNULL (same as Sybase)
    public static final String SELECT_WITH_ISNULL = 
        "SELECT id, username, ISNULL(email, 'no-email@example.com') as email FROM users";
    
    // Scenario 6: Stored Procedure with Output Parameter
    // Azure SQL Database supports OUTPUT parameters (same as Sybase)
    public static final String CREATE_PROCEDURE_WITH_OUTPUT = 
        "CREATE PROCEDURE get_user_count " +
        "    @count INT OUTPUT " +
        "AS " +
        "BEGIN " +
        "    SELECT @count = COUNT(*) FROM users " +
        "END";
    
    // Scenario 7: Temporary Tables
    // Azure SQL Database supports # temporary tables (same as Sybase)
    public static final String CREATE_TEMP_TABLE = 
        "CREATE TABLE #temp_users (" +
        "    id INT," +
        "    username VARCHAR(50)," +
        "    email VARCHAR(100)" +
        "); " +
        "INSERT INTO #temp_users SELECT id, username, email FROM users WHERE created_date > DATEADD(day, -30, GETDATE())";
    
    // Scenario 8: Transaction with Error Handling
    // Converted to use TRY-CATCH (recommended in Azure SQL Database)
    public static final String TRANSACTION_WITH_ERROR_CHECK = 
        "BEGIN TRY " +
        "    BEGIN TRANSACTION " +
        "        UPDATE users SET email = 'updated@email.com' WHERE id = 1 " +
        "        COMMIT TRANSACTION " +
        "END TRY " +
        "BEGIN CATCH " +
        "    IF @@TRANCOUNT > 0 " +
        "        ROLLBACK TRANSACTION " +
        "    THROW " +
        "END CATCH";
    
    // Scenario 9: Data Type Conversion
    // Azure SQL Database supports CONVERT (same as Sybase)
    public static final String CONVERT_DATA_TYPES = 
        "SELECT " +
        "    CONVERT(VARCHAR(10), id) as id_string, " +
        "    CONVERT(VARCHAR(20), created_date, 120) as date_string " +
        "FROM users";
    
    // Scenario 10: Pagination with OFFSET-FETCH (Azure SQL Database standard)
    // Converted from Sybase TOP START AT to OFFSET-FETCH
    public static final String SELECT_WITH_PAGINATION = 
        "SELECT " +
        "    id, username, email, created_date " +
        "FROM users " +
        "ORDER BY id " +
        "OFFSET 20 ROWS " +
        "FETCH NEXT 10 ROWS ONLY";
}
