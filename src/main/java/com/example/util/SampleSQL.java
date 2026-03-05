package com.example.util;

/**
 * Azure SQL Database SQL statements (migrated from Sybase ASE)
 */
public class SampleSQL {
    
    // Scenario 1: String Concatenation (Azure SQL supports + operator)
    public static final String CONCAT_COLUMNS = 
        "SELECT id, firstname + ' ' + lastname as displayname, username, email, created_date FROM users";
    
    // Scenario 2: TOP N (converted from SET ROWCOUNT)
    public static final String SELECT_TOP_WITH_ROWCOUNT = 
        "SELECT TOP 10 * FROM users ORDER BY id";
    
    // Scenario 3: ISNULL Function (Azure SQL supports ISNULL)
    public static final String SELECT_WITH_ISNULL = 
        "SELECT id, username, ISNULL(email, 'no-email@example.com') as email FROM users";

    
    // Scenario 4: Get Last Identity Value (Azure SQL - use SCOPE_IDENTITY() for safer identity retrieval)
    public static final String INSERT_AND_GET_IDENTITY = 
        "INSERT INTO users (username, email) VALUES ('newuser', 'newuser@example.com'); " +
        "SELECT SCOPE_IDENTITY() as last_id";
    
    // Scenario 5: Transaction with Error Handling (Azure SQL - use TRY...CATCH)
    public static final String TRANSACTION_WITH_ERROR_CHECK = 
        "BEGIN TRY " +
        "    BEGIN TRANSACTION " +
        "        UPDATE users SET email = 'updated@email.com' WHERE id = 1 " +
        "        COMMIT TRANSACTION " +
        "END TRY " +
        "BEGIN CATCH " +
        "    ROLLBACK TRANSACTION " +
        "END CATCH";
    
    // Scenario 6: Pagination (converted from TOP START AT to OFFSET-FETCH)
    public static final String SELECT_WITH_PAGINATION = 
        "SELECT id, username, email, created_date " +
        "FROM users " +
        "ORDER BY id " +
        "OFFSET 20 ROWS FETCH NEXT 10 ROWS ONLY";
}
