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
        // TODO: Replace placeholders with actual Azure SQL Database server name, database name, and managed identity client ID
        // Example: jdbc:sqlserver://myserver.database.windows.net:1433;database=mydb;authentication=ActiveDirectoryMSI;msiClientId=<client-id>
        dataSource.setUrl("jdbc:sqlserver://<server-name>.database.windows.net:1433;" +
                "database=<database-name>;" +
                "authentication=ActiveDirectoryMSI;" +
                "msiClientId=<managed-identity-client-id>;" +
                "encrypt=true;" +
                "trustServerCertificate=false;" +
                "hostNameInCertificate=*.database.windows.net;" +
                "loginTimeout=30;");
        
        // Note: No username/password needed with Managed Identity authentication
        // Alternative: For Service Principal authentication, use:
        // dataSource.setUrl("jdbc:sqlserver://<server>.database.windows.net:1433;" +
        //     "database=<database>;authentication=ActiveDirectoryServicePrincipal;" +
        //     "user=<client-id>;password=<client-secret>;encrypt=true");
        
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
