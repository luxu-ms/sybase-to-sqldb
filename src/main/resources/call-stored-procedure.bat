@echo off
REM Batch script to execute Azure SQL Database stored procedure using sqlcmd

REM Set Azure SQL Database connection details
REM TODO: Replace placeholders with actual Azure SQL Database server name, database name, and managed identity client ID
SET SQLSERVER_NAME=<server-name>.database.windows.net
SET DATABASE_NAME=<database-name>

REM For Managed Identity authentication (passwordless):
REM sqlcmd supports Azure AD authentication with -G flag
REM Note: Managed Identity authentication is typically used from Azure resources (VMs, App Services, etc.)
REM For local development, you may need to use Azure AD user authentication or SQL authentication

REM Execute the stored procedure SQL file using sqlcmd (Azure SQL Database command-line tool)
REM Using Azure AD Interactive authentication (requires user login)
sqlcmd -S %SQLSERVER_NAME% -d %DATABASE_NAME% -G -i stored-procedure.sql -o stored-procedure-output.log

REM Alternative: For SQL Authentication (username/password):
REM SET SQL_USER=<username>
REM SET SQL_PASSWORD=<password>
REM sqlcmd -S %SQLSERVER_NAME% -d %DATABASE_NAME% -U %SQL_USER% -P %SQL_PASSWORD% -i stored-procedure.sql -o stored-procedure-output.log

IF %ERRORLEVEL% EQU 0 (
    echo Stored procedure created successfully!
    echo Output saved to stored-procedure-output.log
) ELSE (
    echo Error creating stored procedure. Check stored-procedure-output.log for details.
)

pause
