# Azure SQL Database Configuration

## Required Environment Variables

Before running the application, set the following environment variables:

### For Managed Identity Authentication (Recommended)

```bash
export AZURE_SQL_SERVER=<your-server-name>
export AZURE_SQL_DATABASE=<your-database-name>
export AZURE_SQL_MSI_CLIENT_ID=<your-managed-identity-client-id>
```

**Windows (PowerShell):**
```powershell
$env:AZURE_SQL_SERVER="<your-server-name>"
$env:AZURE_SQL_DATABASE="<your-database-name>"
$env:AZURE_SQL_MSI_CLIENT_ID="<your-managed-identity-client-id>"
```

### Alternative: Service Principal Authentication

If using Service Principal instead of Managed Identity, modify the DatabaseConnection.java to use:
- `AZURE_SQL_CLIENT_ID` - Service Principal client ID
- `AZURE_SQL_CLIENT_SECRET` - Service Principal client secret

## Example Values

```bash
export AZURE_SQL_SERVER=mycompany-sql-server
export AZURE_SQL_DATABASE=production-db
export AZURE_SQL_MSI_CLIENT_ID=12345678-1234-1234-1234-123456789abc
```

The full connection string will be: `jdbc:sqlserver://mycompany-sql-server.database.windows.net:1433`
