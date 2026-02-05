package com.example.util;

/**
 * Azure SQL Database SQL statements
 */
public class SampleSQL {
    
    // Scenario 1: String Concatenation (compatible with both Sybase and Azure SQL)
    public static final String CONCAT_COLUMNS = 
        "SELECT id, firstname + ' ' + lastname as displayname, username, email, created_date FROM users";
    
    // Scenario 2: TOP N (Azure SQL Database uses TOP directly)
    public static final String SELECT_TOP_WITH_ROWCOUNT = 
        "SELECT TOP 10 * FROM users ORDER BY id";
    
    // Scenario 3: ISNULL Function (compatible with both Sybase and Azure SQL)
    public static final String SELECT_WITH_ISNULL = 
        "SELECT id, username, ISNULL(email, 'no-email@example.com') as email FROM users";

    
    // Scenario 4: Get Last Identity Value (Azure SQL Database - use SCOPE_IDENTITY())
    public static final String INSERT_AND_GET_IDENTITY = 
        "INSERT INTO users (username, email) VALUES ('newuser', 'newuser@example.com'); " +
        "SELECT SCOPE_IDENTITY() as last_id";  // SCOPE_IDENTITY() is safer than @@IDENTITY
    
    // Scenario 5: Transaction with Error Handling (Azure SQL Database uses TRY...CATCH)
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
    
    // Scenario 6: Pagination with OFFSET FETCH (Azure SQL Database standard)
    public static final String SELECT_WITH_PAGINATION = 
        "SELECT id, username, email, created_date " +
        "FROM users " +
        "ORDER BY id " +
        "OFFSET 20 ROWS " +
        "FETCH NEXT 10 ROWS ONLY";
}
