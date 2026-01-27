package com.example.util;

import com.azure.identity.DefaultAzureCredential;
import com.azure.identity.DefaultAzureCredentialBuilder;
import com.microsoft.sqlserver.jdbc.SQLServerDataSource;
import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * Database connection manager for Azure SQL Database
 * Uses passwordless authentication with user-assigned managed identity
 */
public class DatabaseConnection {
    private static BasicDataSource dataSource;
    
    static {
        dataSource = new BasicDataSource();
        
        // Azure SQL Database JDBC driver
        dataSource.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        
        // Azure SQL Database connection string with managed identity authentication
        // Format: jdbc:sqlserver://<server>.database.windows.net:1433;database=<database>;encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;Authentication=ActiveDirectoryManagedIdentity;
        String serverName = System.getenv("AZURE_SQL_SERVER"); // e.g., "myserver.database.windows.net"
        String databaseName = System.getenv("AZURE_SQL_DATABASE"); // e.g., "testdb"
        String managedIdentityClientId = System.getenv("AZURE_MANAGED_IDENTITY_CLIENT_ID"); // User-assigned managed identity client ID
        
        // Use default values for local development if environment variables are not set
        if (serverName == null || serverName.isEmpty()) {
            serverName = "localhost:1433"; // For local testing
        }
        if (databaseName == null || databaseName.isEmpty()) {
            databaseName = "testdb";
        }
        
        // Display connection information
        System.out.println("=== Database Connection Configuration ===");
        System.out.println("Server Name: " + serverName);
        System.out.println("Database Name: " + databaseName);
        System.out.println("Managed Identity Client ID: " + (managedIdentityClientId != null ? managedIdentityClientId : "(not set)"));
        
        // Build connection URL
        StringBuilder urlBuilder = new StringBuilder();
        urlBuilder.append("jdbc:sqlserver://").append(serverName)
                  .append(";database=").append(databaseName)
                  .append(";encrypt=true");
        
        // For localhost/local development, trust server certificate (self-signed)
        // For Azure SQL Database in production, validate the certificate
        if (serverName.contains("localhost") || serverName.contains("127.0.0.1")) {
            urlBuilder.append(";trustServerCertificate=true");
        } else {
            urlBuilder.append(";trustServerCertificate=false")
                      .append(";hostNameInCertificate=*.database.windows.net");
        }
        
        urlBuilder.append(";loginTimeout=30");
        
        // Add authentication method
        if (managedIdentityClientId != null && !managedIdentityClientId.isEmpty()) {
            // User-assigned managed identity
            urlBuilder.append(";Authentication=ActiveDirectoryManagedIdentity")
                      .append(";msiClientId=").append(managedIdentityClientId);
        } else {
            // System-assigned managed identity or local development with SQL authentication
            // For production: Use ActiveDirectoryManagedIdentity
            // For local dev: Fall back to SQL authentication (set username/password)
            String username = System.getenv("AZURE_SQL_USERNAME");
            String password = System.getenv("AZURE_SQL_PASSWORD");
            
            System.out.println("Username: " + (username != null ? username : "(not set)"));
            System.out.println("Password: " + (password != null ? "***" + password.substring(Math.max(0, password.length() - 4)) : "(not set)"));
            System.out.println("=========================================");
            
            if (username != null && !username.isEmpty() && password != null && !password.isEmpty()) {
                // SQL authentication for local development
                dataSource.setUsername(username);
                dataSource.setPassword(password);
            } else {
                // System-assigned managed identity (production)
                urlBuilder.append(";Authentication=ActiveDirectoryManagedIdentity");
            }
        }
        
        dataSource.setUrl(urlBuilder.toString());
        
        // Connection pool settings
        dataSource.setInitialSize(5);
        dataSource.setMaxTotal(10);
        dataSource.setMaxIdle(5);
        dataSource.setMinIdle(2);
        
        // Validation query for Azure SQL Database
        dataSource.setValidationQuery("SELECT 1");
        dataSource.setTestOnBorrow(true);
        dataSource.setTestWhileIdle(true);
        
        /* Alternative: Service Principal Authentication (commented out)
         * To use service principal instead of managed identity:
         * 1. Set environment variables:
         *    - AZURE_CLIENT_ID: Application (client) ID
         *    - AZURE_TENANT_ID: Directory (tenant) ID
         *    - AZURE_CLIENT_SECRET: Client secret
         * 2. Update connection URL:
         *    urlBuilder.append(";Authentication=ActiveDirectoryServicePrincipal")
         *              .append(";AADSecurePrincipalId=").append(System.getenv("AZURE_CLIENT_ID"))
         *              .append(";AADSecurePrincipalSecret=").append(System.getenv("AZURE_CLIENT_SECRET"));
         */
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
