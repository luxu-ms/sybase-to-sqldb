package com.example.util;

/**
 * Azure SQL Database SQL statements (migrated from Sybase ASE)
 */
public class SampleSQL {
    
    // Scenario 1: String Concatenation (CONCAT is compatible with both)
    public static final String CONCAT_COLUMNS = 
        "SELECT id, firstname + ' ' + lastname as displayname, username, email, created_date FROM users";
    
    // Scenario 2: TOP N - Changed from SET ROWCOUNT to TOP clause
    public static final String SELECT_TOP_WITH_ROWCOUNT = 
        "SELECT TOP 10 * FROM users ORDER BY id";
    
    // Scenario 3: ISNULL Function (Compatible with Azure SQL Database)
    public static final String SELECT_WITH_ISNULL = 
        "SELECT id, username, ISNULL(email, 'no-email@example.com') as email FROM users";

    
    // Scenario 4: Get Last Identity Value - Changed to SCOPE_IDENTITY() for Azure SQL Database
    public static final String INSERT_AND_GET_IDENTITY = 
        "INSERT INTO users (username, email) VALUES ('newuser', 'newuser@example.com'); " +
        "SELECT SCOPE_IDENTITY() as last_id";  // Azure SQL uses SCOPE_IDENTITY() which is safer than @@IDENTITY
    
    // Scenario 5: Transaction with Error Handling - Changed to TRY...CATCH
    public static final String TRANSACTION_WITH_ERROR_CHECK = 
        "BEGIN TRY " +
        "    BEGIN TRANSACTION " +
        "        UPDATE users SET email = 'updated@email.com' WHERE id = 1 " +
        "    COMMIT TRANSACTION " +
        "END TRY " +
        "BEGIN CATCH " +
        "    ROLLBACK TRANSACTION " +
        "END CATCH";
    
    // Scenario 6: Pagination - Changed from TOP START AT to OFFSET-FETCH
    public static final String SELECT_WITH_PAGINATION = 
        "SELECT id, username, email, created_date " +
        "FROM users " +
        "ORDER BY id " +
        "OFFSET 20 ROWS " +
        "FETCH NEXT 10 ROWS ONLY";
}
