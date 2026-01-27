# Azure SQL Database Web Application

A Java web application using JSP, Servlet, and Azure SQL Database, designed to run on Apache Tomcat. This application has been migrated from Sybase ASE to Azure SQL Database with passwordless authentication using managed identity.

## Project Structure

```
sybase-to-sqldb/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/
│   │   │       ├── dao/          # Data Access Objects
│   │   │       ├── model/        # Model classes
│   │   │       ├── servlet/      # Servlets
│   │   │       └── util/         # Utility classes
│   │   ├── resources/
│   │   │   └── database.sql      # Database schema
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   ├── views/        # JSP pages
│   │       │   └── web.xml       # Web application config
│   │       └── index.jsp         # Home page
└── pom.xml                       # Maven configuration
```

## Prerequisites

- JDK 8 or higher
- Apache Maven 3.6+
- Apache Tomcat 9.0+
- Azure SQL Database instance
- Azure Managed Identity (for passwordless authentication in production)

## Configuration

### Azure SQL Database Setup

1. Create an Azure SQL Database instance
2. Configure firewall rules to allow access from your application
3. Set up user-assigned managed identity for your Azure resource (e.g., App Service, VM)
4. Grant database access to the managed identity:

```sql
CREATE USER [your-managed-identity-name] FROM EXTERNAL PROVIDER;
ALTER ROLE db_datareader ADD MEMBER [your-managed-identity-name];
ALTER ROLE db_datawriter ADD MEMBER [your-managed-identity-name];
ALTER ROLE db_ddladmin ADD MEMBER [your-managed-identity-name];
```

### Environment Variables

Set the following environment variables for your application:

**For Production (Managed Identity):**
```bash
AZURE_SQL_SERVER=myserver.database.windows.net
AZURE_SQL_DATABASE=testdb
AZURE_MANAGED_IDENTITY_CLIENT_ID=<your-managed-identity-client-id>
```

**For Local Development (SQL Authentication):**
```bash
AZURE_SQL_SERVER=localhost:1433
AZURE_SQL_DATABASE=testdb
AZURE_SQL_USERNAME=sa
AZURE_SQL_PASSWORD=YourStrong!Passw0rd
```

### Alternative: Service Principal Authentication

To use service principal instead of managed identity, uncomment the service principal code in `DatabaseConnection.java` and set:

```bash
AZURE_CLIENT_ID=<application-client-id>
AZURE_TENANT_ID=<directory-tenant-id>
AZURE_CLIENT_SECRET=<client-secret>
```

## Build and Deploy

### Build the WAR file

```bash
mvn clean package
```

This will create `azure-sqldb-web-app.war` in the `target` directory.

### Deploy to Tomcat

1. Copy the WAR file to Tomcat's `webapps` directory:
```bash
cp target/azure-sqldb-web-app.war $TOMCAT_HOME/webapps/
```

2. Start Tomcat:
```bash
$TOMCAT_HOME/bin/startup.sh   # Linux/Mac
$TOMCAT_HOME/bin/startup.bat  # Windows
```

3. Access the application at: `http://localhost:8080/azure-sqldb-web-app/`

### Deploy to Azure App Service

```bash
# Login to Azure
az login

# Deploy the WAR file
az webapp deploy --resource-group <resource-group> --name <app-name> --src-path target/azure-sqldb-web-app.war --type war
```

## Features

- User management (CRUD operations)
- Connection pooling with Apache DBCP
- JSP views with JSTL
- Servlet-based MVC architecture
- Azure SQL Database integration with passwordless authentication
- Managed identity support for secure, credential-free connections

## Application Endpoints

- `/` - Home page
- `/users?action=list` - List all users
- `/users?action=edit&id=<id>` - Edit user
- `/users?action=delete&id=<id>` - Delete user
- `/WEB-INF/views/user-form.jsp` - Add new user

## Migration from Sybase ASE

This application was migrated from Sybase ASE to Azure SQL Database. Key changes:

1. **JDBC Driver**: Replaced jTDS/jConnect with Microsoft SQL Server JDBC driver
2. **Authentication**: Implemented passwordless authentication using Azure managed identity
3. **SQL Syntax**: 
   - Converted `SET ROWCOUNT` to `TOP` clause
   - Updated `IDENTITY` to `IDENTITY(1,1)` for clarity
   - Converted error handling from `@@ERROR` to `TRY-CATCH` blocks
   - Changed pagination from `TOP START AT` to `OFFSET-FETCH`
4. **Dependencies**: Added Azure Identity SDK for managed identity authentication
5. **Connection String**: Updated to Azure SQL Database format with encryption and certificate validation

## Troubleshooting

### Connection Issues
- Verify Azure SQL Database firewall rules allow your IP address
- Check that managed identity has proper database permissions
- Verify environment variables are set correctly
- For local development, ensure SQL Server is running

### Authentication Errors
- Verify managed identity is configured correctly
- Check that the identity has been granted database access
- For service principal, verify client ID, tenant ID, and secret are correct

### 404 Errors
- Verify the WAR is deployed correctly in Tomcat
- Check Tomcat logs in `$TOMCAT_HOME/logs/`

## License

This project is provided as-is for educational purposes.
