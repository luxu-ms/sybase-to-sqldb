package com.example.util;

import com.azure.identity.DefaultAzureCredential;
import com.azure.identity.DefaultAzureCredentialBuilder;
import com.microsoft.sqlserver.jdbc.SQLServerDataSource;
import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnection {
    private static BasicDataSource dataSource;
    
    static {
        try {
            // Use passwordless authentication with Azure Managed Identity
            DefaultAzureCredential credential = new DefaultAzureCredentialBuilder().build();
            String accessToken = credential.getToken(new com.azure.core.credential.TokenRequestContext()
                .addScopes("https://database.windows.net/.default")).block().getToken();
            
            dataSource = new BasicDataSource();
            dataSource.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            
            // Azure SQL Database connection string with managed identity
            // Replace with your actual Azure SQL Database server and database name
            dataSource.setUrl("jdbc:sqlserver://your-server.database.windows.net:1433;" +
                "database=your-database;" +
                "encrypt=true;" +
                "trustServerCertificate=false;" +
                "hostNameInCertificate=*.database.windows.net;" +
                "loginTimeout=30;" +
                "authentication=ActiveDirectoryManagedIdentity;");
            
            // Connection pool settings
            dataSource.setInitialSize(5);
            dataSource.setMaxTotal(10);
            dataSource.setMaxIdle(5);
            dataSource.setMinIdle(2);
            
            // Validation query for Azure SQL Database
            dataSource.setValidationQuery("SELECT 1");
            dataSource.setTestOnBorrow(true);
            dataSource.setTestWhileIdle(true);
            
            // Alternative: Use Service Principal authentication (uncomment if needed)
            /*
            dataSource.setUrl("jdbc:sqlserver://your-server.database.windows.net:1433;" +
                "database=your-database;" +
                "encrypt=true;" +
                "trustServerCertificate=false;" +
                "hostNameInCertificate=*.database.windows.net;" +
                "loginTimeout=30;" +
                "authentication=ActiveDirectoryServicePrincipal;");
            // Set service principal credentials via connection properties or environment variables
            */
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize database connection", e);
        }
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
