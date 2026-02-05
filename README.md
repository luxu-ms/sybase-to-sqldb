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
- Azure SQL Database

## Configuration

### Database Setup

1. Execute the SQL script in `src/main/resources/database.sql` to create the required tables
2. Configure Azure SQL Database connection in `src/main/java/com/example/util/DatabaseConnection.java`:
   - The application uses passwordless authentication with Azure Managed Identity
   - URL format: `jdbc:sqlserver://<server-name>.database.windows.net:1433;database=<database-name>;authentication=ActiveDirectoryMSI;`
   - For local development, you can use Azure AD authentication or SQL authentication

### Azure SQL Database JDBC Driver

The Microsoft JDBC Driver for SQL Server is specified in the pom.xml and will be automatically downloaded from Maven Central.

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
- Azure SQL Database integration with passwordless authentication using Managed Identity

## Application Endpoints

- `/` - Home page
- `/users?action=list` - List all users
- `/users?action=edit&id=<id>` - Edit user
- `/users?action=delete&id=<id>` - Delete user
- `/WEB-INF/views/user-form.jsp` - Add new user

## Troubleshooting

### Connection Issues
- Verify Azure SQL Database server is running and accessible
- Ensure firewall rules are configured to allow connections from your application
- For Managed Identity authentication, verify the identity is assigned to your application and has appropriate database permissions
- Check firewall settings
- Verify Azure SQL Database connection string and authentication settings in DatabaseConnection.java
- For Managed Identity, ensure the identity has db_datareader and db_datawriter roles assigned

### ClassNotFoundException for JDBC driver
- The Microsoft JDBC Driver for SQL Server should be automatically downloaded by Maven
- If issues persist, run `mvn clean install` to refresh dependencies

### 404 Errors
- Verify the WAR is deployed correctly in Tomcat
- Check Tomcat logs in `$TOMCAT_HOME/logs/`

## License

This project is provided as-is for educational purposes.
