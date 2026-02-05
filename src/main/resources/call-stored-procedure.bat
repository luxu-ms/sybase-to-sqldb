@echo off
REM Batch script to execute Azure SQL Database stored procedure using sqlcmd

REM Set Azure SQL Database connection details
REM Replace these values with your actual Azure SQL Database server and credentials
SET AZURE_SQL_SERVER=your-server.database.windows.net
SET AZURE_SQL_DATABASE=your-database
SET AZURE_SQL_USER=your-username
SET AZURE_SQL_PASSWORD=your-password

REM Execute the stored procedure SQL file using sqlcmd (SQL Server command-line tool)
REM Using -G for Azure Active Directory authentication with managed identity (recommended)
REM Uncomment the line below for managed identity authentication:
REM sqlcmd -S %AZURE_SQL_SERVER% -d %AZURE_SQL_DATABASE% -G -i stored-procedure.sql -o stored-procedure-output.log

REM For SQL authentication (username/password), use:
sqlcmd -S %AZURE_SQL_SERVER% -d %AZURE_SQL_DATABASE% -U %AZURE_SQL_USER% -P %AZURE_SQL_PASSWORD% -i stored-procedure.sql -o stored-procedure-output.log

IF %ERRORLEVEL% EQU 0 (
    echo Stored procedure created successfully!
    echo Output saved to stored-procedure-output.log
) ELSE (
    echo Error creating stored procedure. Check stored-procedure-output.log for details.
)

pause
