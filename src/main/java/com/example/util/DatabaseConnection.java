package com.example.util;

import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnection {
    private static BasicDataSource dataSource;
    
    static {
        dataSource = new BasicDataSource();
        
        // Microsoft JDBC Driver for SQL Server
        dataSource.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        
        // Azure SQL Database connection with Managed Identity (Passwordless)
        // Configuration via environment variables for security and flexibility
        String serverName = System.getenv("AZURE_SQL_SERVER");
        String databaseName = System.getenv("AZURE_SQL_DATABASE");
        String msiClientId = System.getenv("AZURE_SQL_MSI_CLIENT_ID");
        
        if (serverName == null || databaseName == null || msiClientId == null) {
            throw new IllegalStateException("Required environment variables not set: " +
                "AZURE_SQL_SERVER, AZURE_SQL_DATABASE, AZURE_SQL_MSI_CLIENT_ID");
        }
        
        dataSource.setUrl(String.format("jdbc:sqlserver://%s.database.windows.net:1433;" +
                "database=%s;" +
                "authentication=ActiveDirectoryMSI;" +
                "msiClientId=%s;" +
                "encrypt=true;" +
                "trustServerCertificate=false;" +
                "hostNameInCertificate=*.database.windows.net;" +
                "loginTimeout=30;", serverName, databaseName, msiClientId));
        
        // Note: No username/password needed with Managed Identity authentication
        // Alternative: For Service Principal authentication, use environment variables:
        // String clientId = System.getenv("AZURE_SQL_CLIENT_ID");
        // String clientSecret = System.getenv("AZURE_SQL_CLIENT_SECRET");
        // dataSource.setUrl(String.format("jdbc:sqlserver://%s.database.windows.net:1433;" +
        //     "database=%s;authentication=ActiveDirectoryServicePrincipal;" +
        //     "user=%s;password=%s;encrypt=true", serverName, databaseName, clientId, clientSecret));
        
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
