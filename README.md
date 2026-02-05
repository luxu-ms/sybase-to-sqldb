# Azure SQL Database Web Application

A Java web application using JSP, Servlet, and Azure SQL Database, designed to run on Apache Tomcat.

## Project Structure

```
azure-sql-web-app/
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

1. Execute the SQL script in `src/main/resources/database.sql` to create the required tables
2. Update database connection settings in `src/main/java/com/example/util/DatabaseConnection.java`:
   - URL: `jdbc:sqlserver://<server-name>.database.windows.net:1433;database=<database-name>;encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;`
   - Authentication: Managed Identity (user-assigned)

### Authentication

The application uses passwordless authentication with user-assigned managed identity for Azure SQL Database. The Microsoft SQL Server JDBC Driver and Azure Identity libraries are included in the pom.xml.

For local development or service principal authentication, you can configure alternative authentication methods as documented in the code comments.

## Build and Deploy

### Build the WAR file

```bash
mvn clean package
```

This will create `azure-sql-web-app.war` in the `target` directory.

### Deploy to Tomcat

1. Copy the WAR file to Tomcat's `webapps` directory:
```bash
cp target/azure-sql-web-app.war $TOMCAT_HOME/webapps/
```

2. Start Tomcat:
```bash
$TOMCAT_HOME/bin/startup.sh   # Linux/Mac
$TOMCAT_HOME/bin/startup.bat  # Windows
```

3. Access the application at: `http://localhost:8080/azure-sql-web-app/`

## Features

- User management (CRUD operations)
- Connection pooling with Apache DBCP
- JSP views with JSTL
- Servlet-based MVC architecture
- Azure SQL Database integration
- Passwordless authentication with managed identity

## Application Endpoints

- `/` - Home page
- `/users?action=list` - List all users
- `/users?action=edit&id=<id>` - Edit user
- `/users?action=delete&id=<id>` - Delete user
- `/WEB-INF/views/user-form.jsp` - Add new user

## Troubleshooting

### Connection Issues
- Verify Azure SQL Database is accessible and firewall rules are configured
- Check network connectivity and firewall settings
- Verify managed identity has proper permissions on the Azure SQL Database
- Ensure the managed identity client ID is correctly configured in DatabaseConnection.java

### Authentication Issues
- Verify the user-assigned managed identity is properly configured
- Check that the managed identity has necessary SQL database roles assigned
- Review Azure Identity library logs for authentication errors

### 404 Errors
- Verify the WAR is deployed correctly in Tomcat
- Check Tomcat logs in `$TOMCAT_HOME/logs/`

## License

This project is provided as-is for educational purposes.
