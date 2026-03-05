@echo off
REM Batch script to execute Azure SQL Database stored procedure using sqlcmd

REM Set Azure SQL Database connection details
SET SQL_SERVER=your-server.database.windows.net
SET SQL_DATABASE=testdb
SET SQL_USER=your-username
SET SQL_PASSWORD=your-password

REM Execute the stored procedure SQL file using sqlcmd (Azure SQL Database command-line tool)
sqlcmd -S %SQL_SERVER% -d %SQL_DATABASE% -U %SQL_USER% -P %SQL_PASSWORD% -i stored-procedure.sql -o stored-procedure-output.log

IF %ERRORLEVEL% EQU 0 (
    echo Stored procedure created successfully!
    echo Output saved to stored-procedure-output.log
) ELSE (
    echo Error creating stored procedure. Check stored-procedure-output.log for details.
)

pause
