@echo off
REM Batch script to execute Azure SQL Database stored procedure using sqlcmd

REM Set Azure SQL Database connection details
REM Use environment variables or update these values
SET AZURE_SQL_SERVER=%AZURE_SQL_SERVER%
SET AZURE_SQL_DATABASE=%AZURE_SQL_DATABASE%
SET AZURE_SQL_USER=%AZURE_SQL_USER%

REM For Managed Identity authentication, use Azure CLI or configure connection string
REM For local development with SQL authentication:
REM sqlcmd -S %AZURE_SQL_SERVER% -d %AZURE_SQL_DATABASE% -U %AZURE_SQL_USER% -P %AZURE_SQL_PASSWORD% -i stored-procedure.sql -o stored-procedure-output.log

REM For Azure Managed Identity (recommended for production):
REM Use Azure CLI authentication: az login
REM Then execute: sqlcmd -S %AZURE_SQL_SERVER% -d %AZURE_SQL_DATABASE% -G -i stored-procedure.sql -o stored-procedure-output.log

echo Note: Azure SQL Database uses sqlcmd instead of Sybase isql
echo For Managed Identity authentication, ensure you are logged in via Azure CLI (az login)
echo Then run: sqlcmd -S %AZURE_SQL_SERVER% -d %AZURE_SQL_DATABASE% -G -i stored-procedure.sql -o stored-procedure-output.log

pause

