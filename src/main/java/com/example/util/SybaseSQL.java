package com.example.util;

/**
 * Azure SQL Database compatible SQL statements
 * Migrated from Sybase ASE to Azure SQL Database
 */
public class SybaseSQL {
    
    // Scenario 1: Identity/Auto-Increment Columns
    // Azure SQL Database uses IDENTITY similar to Sybase
    public static final String CREATE_TABLE_WITH_IDENTITY = 
        "CREATE TABLE users (" +
        "    id INT IDENTITY(1,1) PRIMARY KEY," +
        "    username VARCHAR(50) NOT NULL," +
        "    email VARCHAR(100) NOT NULL," +
        "    created_date DATETIME DEFAULT GETDATE()" +
        ")";
    
    // Scenario 2: Date Functions - GETDATE()
    // GETDATE() is compatible with Azure SQL Database
    public static final String SELECT_CURRENT_DATE = 
        "SELECT GETDATE() as current_date";
    
    // Scenario 3: String Concatenation
    // Azure SQL Database supports + operator and CONCAT function
    public static final String CONCAT_COLUMNS = 
        "SELECT username + ' - ' + email as user_info FROM users";
    
    // Scenario 4: TOP N - Azure SQL Database uses TOP directly
    // No need for ROWCOUNT in Azure SQL Database
    public static final String SELECT_TOP_WITH_ROWCOUNT = 
        "SELECT TOP 10 * FROM users ORDER BY id";
    
    // Scenario 5: ISNULL Function
    // ISNULL() is compatible with Azure SQL Database
    public static final String SELECT_WITH_ISNULL = 
        "SELECT id, username, ISNULL(email, 'no-email@example.com') as email FROM users";
    
    // Scenario 6: Stored Procedure with Output Parameter
    // Azure SQL Database syntax is similar to Sybase
    public static final String CREATE_PROCEDURE_WITH_OUTPUT = 
        "CREATE PROCEDURE get_user_count " +
        "    @count INT OUTPUT " +
        "AS " +
        "BEGIN " +
        "    SELECT @count = COUNT(*) FROM users " +
        "END";
    
    // Scenario 7: Temporary Tables
    // Azure SQL Database uses # prefix for temp tables (same as Sybase)
    public static final String CREATE_TEMP_TABLE = 
        "CREATE TABLE #temp_users (" +
        "    id INT," +
        "    username VARCHAR(50)," +
        "    email VARCHAR(100)" +
        "); " +
        "INSERT INTO #temp_users SELECT id, username, email FROM users WHERE created_date > DATEADD(day, -30, GETDATE())";
    
    // Scenario 8: Transaction with Error Handling
    // Azure SQL Database uses TRY-CATCH instead of @@ERROR
    public static final String TRANSACTION_WITH_ERROR_CHECK = 
        "BEGIN TRY " +
        "    BEGIN TRANSACTION " +
        "        UPDATE users SET email = 'updated@email.com' WHERE id = 1 " +
        "    COMMIT TRANSACTION " +
        "END TRY " +
        "BEGIN CATCH " +
        "    IF @@TRANCOUNT > 0 " +
        "        ROLLBACK TRANSACTION " +
        "    THROW; " +
        "END CATCH";
    
    // Scenario 9: Data Type Conversion
    // Azure SQL Database uses CONVERT similar to Sybase
    public static final String CONVERT_DATA_TYPES = 
        "SELECT " +
        "    CONVERT(VARCHAR(10), id) as id_string, " +
        "    CONVERT(VARCHAR(20), created_date, 120) as date_string " +
        "FROM users";
    
    // Scenario 10: Pagination with OFFSET-FETCH (Azure SQL Database standard)
    // Azure SQL Database uses OFFSET-FETCH instead of TOP START AT
    public static final String SELECT_WITH_PAGINATION = 
        "SELECT " +
        "    id, username, email, created_date " +
        "FROM users " +
        "ORDER BY id " +
        "OFFSET 20 ROWS FETCH NEXT 10 ROWS ONLY";
}
