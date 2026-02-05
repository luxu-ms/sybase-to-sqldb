@echo off
REM Batch script to execute stored procedure on Azure SQL Database using sqlcmd

REM Set Azure SQL Database connection details (use environment variables or update values)
SET AZURE_SERVER=%AZURE_SQL_SERVER%
SET AZURE_DATABASE=%AZURE_SQL_DATABASE%

REM Option 1: Using Azure AD authentication (recommended for managed identity)
REM Execute the stored procedure SQL file using sqlcmd with Azure AD authentication
sqlcmd -S %AZURE_SERVER% -d %AZURE_DATABASE% -G -i stored-procedure.sql -o stored-procedure-output.log

REM Option 2: Using SQL authentication (for local development)
REM Uncomment the lines below and comment out the sqlcmd command above to use SQL authentication
REM SET AZURE_USER=%AZURE_SQL_USERNAME%
REM SET AZURE_PASSWORD=%AZURE_SQL_PASSWORD%
REM sqlcmd -S %AZURE_SERVER% -d %AZURE_DATABASE% -U %AZURE_USER% -P %AZURE_PASSWORD% -i stored-procedure.sql -o stored-procedure-output.log

IF %ERRORLEVEL% EQU 0 (
    echo Stored procedure created successfully!
    echo Output saved to stored-procedure-output.log
) ELSE (
    echo Error creating stored procedure. Check stored-procedure-output.log for details.
)

pause
