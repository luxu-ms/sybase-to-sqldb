package com.example.util;

/**
 * Azure SQL Database SQL statements (migrated from Sybase ASE)
 */
public class SampleSQL {
    
    // Scenario 1: String Concatenation
    public static final String CONCAT_COLUMNS = 
        "SELECT id, firstname + ' ' + lastname as displayname, username, email, created_date FROM users";
    
    // Scenario 2: TOP N - Azure SQL Database uses TOP without ROWCOUNT
    public static final String SELECT_TOP_WITH_ROWCOUNT = 
        "SELECT TOP 10 * FROM users ORDER BY id";
    
    // Scenario 3: ISNULL Function (compatible with Azure SQL Database)
    public static final String SELECT_WITH_ISNULL = 
        "SELECT id, username, ISNULL(email, 'no-email@example.com') as email FROM users";

    
    // Scenario 4: Get Last Identity Value - Azure SQL Database
    public static final String INSERT_AND_GET_IDENTITY = 
        "INSERT INTO users (username, email) VALUES ('newuser', 'newuser@example.com'); " +
        "SELECT SCOPE_IDENTITY() as last_id";  // Changed from @@IDENTITY to SCOPE_IDENTITY() for better safety
    
    // Scenario 5: Transaction with Error Handling - Azure SQL Database uses TRY...CATCH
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
    
    // Scenario 6: Pagination - Azure SQL Database uses OFFSET...FETCH
    public static final String SELECT_WITH_PAGINATION = 
        "SELECT id, username, email, created_date " +
        "FROM users " +
        "ORDER BY id " +
        "OFFSET 20 ROWS FETCH NEXT 10 ROWS ONLY";  // Changed from TOP START AT to OFFSET...FETCH
}

