package com.example.util;

/**
 * Azure SQL Database SQL statements (migrated from Sybase ASE)
 */
public class SampleSQL {
    
    // Scenario 1: String Concatenation (compatible with both Sybase and Azure SQL)
    public static final String CONCAT_COLUMNS = 
        "SELECT id, firstname + ' ' + lastname as displayname, username, email, created_date FROM users";
    
    // Scenario 2: TOP N (migrated from ROWCOUNT to TOP clause)
    // Old Sybase: SET ROWCOUNT 10; SELECT * FROM users ORDER BY id; SET ROWCOUNT 0
    public static final String SELECT_TOP_WITH_ROWCOUNT = 
        "SELECT TOP 10 * FROM users ORDER BY id";
    
    // Scenario 3: ISNULL Function (compatible with both Sybase and Azure SQL)
    public static final String SELECT_WITH_ISNULL = 
        "SELECT id, username, ISNULL(email, 'no-email@example.com') as email FROM users";

    
    // Scenario 4: Get Last Identity Value (migrated from @@IDENTITY to SCOPE_IDENTITY())
    // Old Sybase: SELECT @@IDENTITY
    // Azure SQL: SCOPE_IDENTITY() is safer as it returns the last identity value in the current scope
    public static final String INSERT_AND_GET_IDENTITY = 
        "INSERT INTO users (username, email) VALUES ('newuser', 'newuser@example.com'); " +
        "SELECT SCOPE_IDENTITY() as last_id";
    
    // Scenario 5: Transaction with Error Handling (migrated from @@ERROR to TRY...CATCH)
    // Old Sybase: IF @@ERROR <> 0 ROLLBACK ELSE COMMIT
    // Azure SQL: Use TRY...CATCH blocks for better error handling
    public static final String TRANSACTION_WITH_ERROR_CHECK = 
        "BEGIN TRANSACTION " +
        "    BEGIN TRY " +
        "        UPDATE users SET email = 'updated@email.com' WHERE id = 1; " +
        "        COMMIT TRANSACTION; " +
        "    END TRY " +
        "    BEGIN CATCH " +
        "        ROLLBACK TRANSACTION; " +
        "        THROW; " +
        "    END CATCH";
    
    // Scenario 6: Pagination (migrated from TOP START AT to OFFSET FETCH)
    // Old Sybase: SELECT TOP 10 START AT 21
    // Azure SQL: Use OFFSET...FETCH for pagination (SQL Server 2012+)
    public static final String SELECT_WITH_PAGINATION = 
        "SELECT id, username, email, created_date " +
        "FROM users " +
        "ORDER BY id " +
        "OFFSET 20 ROWS FETCH NEXT 10 ROWS ONLY";
}
