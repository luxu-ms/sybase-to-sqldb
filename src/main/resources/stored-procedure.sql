-- Stored Procedure with Error Handling - Updated for Azure SQL Database
-- Changed from Sybase @@ERROR to TRY...CATCH pattern
CREATE OR ALTER PROCEDURE update_user_email
    @user_id INT,
    @new_email VARCHAR(100)
AS
BEGIN
    BEGIN TRY
        UPDATE users SET email = @new_email WHERE id = @user_id
        RETURN 0
    END TRY
    BEGIN CATCH
        RETURN -1
    END CATCH
END