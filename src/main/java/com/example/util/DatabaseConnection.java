package com.example.util;

import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnection {
    private static BasicDataSource dataSource;
    
    static {
        dataSource = new BasicDataSource();
        
        // Azure SQL Database JDBC Driver
        dataSource.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        
        // Get connection parameters from environment variables
        String server = System.getenv("AZURE_SQL_SERVER"); // e.g., "myserver.database.windows.net"
        String database = System.getenv("AZURE_SQL_DATABASE"); // e.g., "testdb"
        String msiClientId = System.getenv("AZURE_MANAGED_IDENTITY_CLIENT_ID"); // User-assigned managed identity client ID
        String sqlUsername = System.getenv("AZURE_SQL_USERNAME"); // SQL authentication username (for local dev)
        String sqlPassword = System.getenv("AZURE_SQL_PASSWORD"); // SQL authentication password (for local dev)
        
        // Determine authentication method: Prioritize SQL Authentication for local dev, fallback to Managed Identity for Azure
        boolean useSqlAuth = sqlUsername != null && !sqlUsername.isEmpty() && sqlPassword != null && !sqlPassword.isEmpty();
        boolean useManagedIdentity = !useSqlAuth && (msiClientId != null && !msiClientId.isEmpty());
        
        String connectionUrl;
        
        if (useSqlAuth) {
            // Use SQL Authentication (for local development)
            System.out.println("Using Azure SQL Database with SQL Authentication (username/password)");
            connectionUrl = String.format(
                "jdbc:sqlserver://%s:1433;databaseName=%s;encrypt=true;trustServerCertificate=false;loginTimeout=30;",
                server != null ? server : "your-server.database.windows.net",
                database != null ? database : "testdb"
            );
            dataSource.setUrl(connectionUrl);
            dataSource.setUsername(sqlUsername);
            dataSource.setPassword(sqlPassword);
        } else if (useManagedIdentity) {
            // Use Managed Identity authentication (for Azure deployment)
            System.out.println("Using Azure SQL Database with Managed Identity authentication");
            connectionUrl = String.format(
                "jdbc:sqlserver://%s:1433;databaseName=%s;authentication=ActiveDirectoryMSI;msiClientId=%s;encrypt=true;trustServerCertificate=false;loginTimeout=30;",
                server != null ? server : "your-server.database.windows.net",
                database != null ? database : "testdb",
                msiClientId
            );
            dataSource.setUrl(connectionUrl);
        } else {
            // No valid credentials provided
            System.err.println("WARNING: No valid Azure SQL credentials found!");
            System.err.println("Please set one of the following:");
            System.err.println("  1. AZURE_MANAGED_IDENTITY_CLIENT_ID (for Managed Identity authentication)");
            System.err.println("  2. AZURE_SQL_USERNAME and AZURE_SQL_PASSWORD (for SQL authentication)");
            
            // Set a default connection URL to prevent null pointer exceptions
            connectionUrl = String.format(
                "jdbc:sqlserver://%s:1433;databaseName=%s;encrypt=true;trustServerCertificate=false;loginTimeout=30;",
                server != null ? server : "your-server.database.windows.net",
                database != null ? database : "testdb"
            );
            dataSource.setUrl(connectionUrl);
        }
        
        // Connection pool settings
        dataSource.setInitialSize(5);
        dataSource.setMaxTotal(10);
        dataSource.setMaxIdle(5);
        dataSource.setMinIdle(2);
        
        // Validation query for Azure SQL Database
        dataSource.setValidationQuery("SELECT 1");
        dataSource.setTestOnBorrow(true);
        dataSource.setTestWhileIdle(true);
    }
    
    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
    
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
