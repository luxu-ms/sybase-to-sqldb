package com.example.util;

import com.azure.identity.DefaultAzureCredentialBuilder;
import com.microsoft.sqlserver.jdbc.SQLServerDataSource;
import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnection {
    private static BasicDataSource dataSource;
    
    static {
        dataSource = new BasicDataSource();
        dataSource.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        
        // Azure SQL Database connection string with Managed Identity
        // Replace with your Azure SQL Database server and database name
        String serverName = System.getenv("AZURE_SQL_SERVER"); // e.g., "myserver.database.windows.net"
        String databaseName = System.getenv("AZURE_SQL_DATABASE"); // e.g., "testdb"
        
        // Use passwordless authentication with user-assigned managed identity
        // For user-assigned managed identity, set the client ID
        String managedIdentityClientId = System.getenv("AZURE_CLIENT_ID");
        
        if (serverName != null && databaseName != null) {
            String url = String.format(
                "jdbc:sqlserver://%s:1433;database=%s;encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;authentication=ActiveDirectoryMSI;msiClientId=%s",
                serverName, databaseName, managedIdentityClientId != null ? managedIdentityClientId : ""
            );
            dataSource.setUrl(url);
        } else {
            // Fallback for local development or if environment variables not set
            // Alternative: Use Service Principal authentication by setting these properties:
            // authentication=ActiveDirectoryServicePrincipal;user=<client-id>;password=<client-secret>
            dataSource.setUrl("jdbc:sqlserver://localhost:1433;database=testdb;encrypt=true;trustServerCertificate=true");
            dataSource.setUsername("sa");
            dataSource.setPassword("YourStrong@Passw0rd");
        }
        
        // Connection pool settings
        dataSource.setInitialSize(5);
        dataSource.setMaxTotal(10);
        dataSource.setMaxIdle(5);
        dataSource.setMinIdle(2);
        
        // Azure SQL Database validation query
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

