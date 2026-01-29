# Azure SQL Database Web Application

A Java web application using JSP, Servlet, and Azure SQL Database, designed to run on Apache Tomcat.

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

- JDK 11 or higher
- Apache Maven 3.6+
- Apache Tomcat 9.0+
- Azure SQL Database instance

## Configuration

### Azure SQL Database Setup

1. Create an Azure SQL Database instance in the Azure Portal
2. Execute the SQL script in `src/main/resources/database.sql` to create the required tables
3. Configure managed identity authentication:
   - Enable system-assigned or user-assigned managed identity on your Azure resource (e.g., App Service, VM)
   - Grant the managed identity access to your Azure SQL Database:
     ```sql
     CREATE USER [your-managed-identity-name] FROM EXTERNAL PROVIDER;
     ALTER ROLE db_datareader ADD MEMBER [your-managed-identity-name];
     ALTER ROLE db_datawriter ADD MEMBER [your-managed-identity-name];
     ```
4. Set environment variables:
   - `AZURE_SQL_SERVER`: Your server name (e.g., `myserver.database.windows.net`)
   - `AZURE_SQL_DATABASE`: Your database name (e.g., `testdb`)

### Alternative: Service Principal Authentication

Instead of managed identity, you can use service principal authentication by setting these environment variables:
- `AZURE_CLIENT_ID`: Application/Client ID
- `AZURE_TENANT_ID`: Directory/Tenant ID
- `AZURE_CLIENT_SECRET`: Client secret

### JDBC Driver

The Microsoft SQL Server JDBC driver is included in the dependencies in `pom.xml`. Maven will automatically download it during the build process.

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

## Features

- User management (CRUD operations)
- Connection pooling with Apache DBCP
- JSP views with JSTL
- Servlet-based MVC architecture
- Azure SQL Database integration with passwordless authentication
- Managed identity support for secure, credential-free database access

## Application Endpoints

- `/` - Home page
- `/users?action=list` - List all users
- `/users?action=edit&id=<id>` - Edit user
- `/users?action=delete&id=<id>` - Delete user
- `/WEB-INF/views/user-form.jsp` - Add new user

## Troubleshooting

### Connection Issues
- Verify Azure SQL Database server is running and accessible
- Check firewall rules in Azure Portal to allow your IP address or Azure services
- Verify managed identity has proper permissions on the database
- Ensure environment variables `AZURE_SQL_SERVER` and `AZURE_SQL_DATABASE` are set correctly

### Authentication Issues
- For managed identity: Ensure your Azure resource has managed identity enabled
- For service principal: Verify `AZURE_CLIENT_ID`, `AZURE_TENANT_ID`, and `AZURE_CLIENT_SECRET` are set correctly
- Check that the identity has been granted database access using the SQL commands above

### 404 Errors
- Verify the WAR is deployed correctly in Tomcat
- Check Tomcat logs in `$TOMCAT_HOME/logs/`

## Migration Notes

This application has been migrated from Sybase ASE to Azure SQL Database. Key changes include:
- Database driver: jTDS → Microsoft JDBC Driver for SQL Server
- Authentication: Hard-coded credentials → Managed Identity (passwordless)
- SQL compatibility: Sybase-specific syntax updated for Azure SQL Database (e.g., `SET ROWCOUNT` → `TOP`, `@@IDENTITY` → `SCOPE_IDENTITY()`)

## License

This project is provided as-is for educational purposes.
