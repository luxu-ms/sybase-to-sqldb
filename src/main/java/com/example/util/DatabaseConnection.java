package com.example.util;

import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnection {
    private static BasicDataSource dataSource;
    
    static {
        dataSource = new BasicDataSource();
        dataSource.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        
        // Passwordless authentication with user-assigned managed identity
        // For service principal authentication, use: authentication=ActiveDirectoryServicePrincipal;user=<clientId>;password=<clientSecret>
        dataSource.setUrl("jdbc:sqlserver://localhost:1433;database=testdb1;authentication=ActiveDirectoryManagedIdentity;");
        
        // No username/password needed for managed identity authentication
        // dataSource.setUsername("sa");
        // dataSource.setPassword("Welcome1234!");
        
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
