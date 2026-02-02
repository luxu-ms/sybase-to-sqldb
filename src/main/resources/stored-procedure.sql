-- Stored Procedure with Error Handling (Azure SQL Database)
CREATE PROCEDURE update_user_email
    @user_id INT,
    @new_email VARCHAR(100)
AS
BEGIN
    BEGIN TRY
        UPDATE users SET email = @new_email WHERE id = @user_id
    END TRY
    BEGIN CATCH
        -- Azure SQL Database error handling using TRY...CATCH
        THROW;  -- Re-throw the error to the caller
    END CATCH
END
GO
