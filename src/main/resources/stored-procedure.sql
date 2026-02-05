-- Stored Procedure with Error Handling (Azure SQL Database)
CREATE PROCEDURE update_user_email
    @user_id INT,
    @new_email VARCHAR(100)
AS
BEGIN
    BEGIN TRY
        UPDATE users SET email = @new_email WHERE id = @user_id
        RETURN 0
    END TRY
    BEGIN CATCH
        -- Azure SQL Database uses TRY...CATCH for error handling
        RETURN -1
    END CATCH
END