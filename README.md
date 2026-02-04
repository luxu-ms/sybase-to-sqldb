# Azure SQL Database Web Application

A Java web application using JSP, Servlet, and Azure SQL Database, designed to run on Apache Tomcat.

## Project Structure

```
azure-sqldb-web-app/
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
- Azure SQL Database

## Configuration

### Database Setup

1. Create an Azure SQL Database instance in Azure Portal
2. Execute the SQL script in `src/main/resources/database.sql` to create the required tables
3. Configure environment variables for database connection (see AZURE_CONFIG.md):
   - AZURE_SQL_SERVER: your Azure SQL server name
   - AZURE_SQL_DATABASE: your database name
   - AZURE_SQL_MSI_CLIENT_ID: your managed identity client ID

### Authentication

This application uses passwordless authentication with Azure Managed Identity. The Microsoft JDBC Driver for SQL Server and Azure Identity library are included in pom.xml to support this configuration.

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
- Azure SQL Database integration with passwordless authentication (Managed Identity)

## Application Endpoints

- `/` - Home page
- `/users?action=list` - List all users
- `/users?action=edit&id=<id>` - Edit user
- `/users?action=delete&id=<id>` - Delete user
- `/WEB-INF/views/user-form.jsp` - Add new user

## Troubleshooting

### Connection Issues
- Verify Azure SQL Database is accessible
- Check Azure SQL firewall rules
- Verify environment variables are set correctly (see AZURE_CONFIG.md)
- Ensure Managed Identity has appropriate permissions on the database

### Authentication Issues
- Verify AZURE_SQL_MSI_CLIENT_ID is correct
- Check that the managed identity has db_datareader and db_datawriter roles
- For local development, ensure Azure credentials are configured (az login)

### 404 Errors
- Verify the WAR is deployed correctly in Tomcat
- Check Tomcat logs in `$TOMCAT_HOME/logs/`

## License

This project is provided as-is for educational purposes.
