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
2. Update database connection settings in `src/main/java/com/example/util/DatabaseConnection.java`:
   - URL: `jdbc:sqlserver://your-server.database.windows.net:1433;database=your-database;encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;`
   - Authentication: Use Azure Managed Identity (passwordless) or SQL authentication

### Azure SQL Database JDBC Driver

The Microsoft SQL Server JDBC driver (mssql-jdbc) is included in the pom.xml dependencies. The project also includes Azure Identity SDK for passwordless authentication using managed identity.

No additional driver installation is required - Maven will download the necessary dependencies automatically.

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

## Application Endpoints

- `/` - Home page
- `/users?action=list` - List all users
- `/users?action=edit&id=<id>` - Edit user
- `/users?action=delete&id=<id>` - Delete user
- `/WEB-INF/views/user-form.jsp` - Add new user

## Troubleshooting

### Connection Issues
- Verify Azure SQL Database server is running and accessible
- Check firewall settings in Azure Portal (add your IP address to allowed list)
- Verify database credentials in DatabaseConnection.java
- For managed identity authentication, ensure the Azure resource has the proper identity assigned

### Authentication Issues
- For passwordless authentication, verify managed identity is configured
- Ensure the managed identity has appropriate database permissions
- Check that Azure Identity SDK dependencies are included in pom.xml

### 404 Errors
- Verify the WAR is deployed correctly in Tomcat
- Check Tomcat logs in `$TOMCAT_HOME/logs/`

## License

This project is provided as-is for educational purposes.
