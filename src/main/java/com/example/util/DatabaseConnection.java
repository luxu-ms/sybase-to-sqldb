package com.example.util;

import com.azure.identity.DefaultAzureCredentialBuilder;
import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnection {
    private static BasicDataSource dataSource;
    
    static {
        dataSource = new BasicDataSource();
        dataSource.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        
        // Get connection details from environment variables
        String server = System.getenv("AZURE_SQL_SERVER"); // e.g., myserver.database.windows.net
        String database = System.getenv("AZURE_SQL_DATABASE"); // e.g., testdb1
        String msiClientId = System.getenv("AZURE_SQL_MSI_CLIENT_ID"); // Client ID for user-assigned managed identity
        
        // Fallback for local development
        if (server == null) server = "localhost";
        if (database == null) database = "testdb1";
        
        // Detect if running in Azure environment or locally
        boolean isAzureEnvironment = server != null && !server.equals("localhost") && server.contains(".database.windows.net");
        
        String connectionUrl;
        if (isAzureEnvironment) {
            // Azure SQL Database with managed identity authentication
            if (msiClientId != null && !msiClientId.isEmpty()) {
                // User-assigned managed identity with client ID
                connectionUrl = String.format(
                    "jdbc:sqlserver://%s:1433;database=%s;encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;Authentication=ActiveDirectoryMSI;msiClientId=%s;",
                    server, database, msiClientId
                );
            } else {
                // System-assigned managed identity (no client ID needed)
                connectionUrl = String.format(
                    "jdbc:sqlserver://%s:1433;database=%s;encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;Authentication=ActiveDirectoryMSI;",
                    server, database
                );
            }
            
            // Alternative: Use Service Principal authentication (uncomment and configure)
            // String clientId = System.getenv("AZURE_CLIENT_ID");
            // String tenantId = System.getenv("AZURE_TENANT_ID");
            // String clientSecret = System.getenv("AZURE_CLIENT_SECRET");
            // connectionUrl = String.format(
            //     "jdbc:sqlserver://%s:1433;database=%s;encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;Authentication=ActiveDirectoryServicePrincipal;",
            //     server, database
            // );
        } else {
            // Local development with SQL authentication
            connectionUrl = String.format(
                "jdbc:sqlserver://%s:1433;database=%s;encrypt=true;trustServerCertificate=true;loginTimeout=30;",
                server, database
            );
            
            // Use username/password for local development
            String username = System.getenv("AZURE_SQL_USERNAME");
            String password = System.getenv("AZURE_SQL_PASSWORD");
            
            if (username != null) dataSource.setUsername(username);
            if (password != null) dataSource.setPassword(password);
        }
        
        dataSource.setUrl(connectionUrl);
        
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
