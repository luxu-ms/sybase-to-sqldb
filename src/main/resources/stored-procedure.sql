-- Stored Procedure with Error Handling (Azure SQL Database)
-- Migrated from Sybase ASE @@ERROR to TRY...CATCH
CREATE PROCEDURE update_user_email
    @user_id INT,
    @new_email VARCHAR(100)
AS
BEGIN
    -- Use TRY...CATCH for better error handling in Azure SQL Database
    -- Old Sybase: IF @@ERROR <> 0 RETURN -1
    -- New Azure SQL: TRY...CATCH blocks
    BEGIN TRY
        UPDATE users SET email = @new_email WHERE id = @user_id;
        RETURN 0;  -- Success
    END TRY
    BEGIN CATCH
        -- Error occurred, return error code
        -- You can also use ERROR_MESSAGE(), ERROR_NUMBER(), etc. for detailed error info
        RETURN -1;  -- Error
    END CATCH
END