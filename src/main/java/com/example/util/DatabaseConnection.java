package com.example.util;

import org.apache.commons.dbcp2.BasicDataSource;
import com.azure.identity.ManagedIdentityCredential;
import com.azure.identity.ManagedIdentityCredentialBuilder;
import com.microsoft.sqlserver.jdbc.SQLServerDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnection {
    private static BasicDataSource dataSource;
    
    static {
        dataSource = new BasicDataSource();
        
        // Azure SQL Database JDBC Driver
        dataSource.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        
        // Azure SQL Database connection string with Managed Identity authentication
        // Format: jdbc:sqlserver://<server>.database.windows.net:1433;databaseName=<database>;authentication=ActiveDirectoryMSI;msiClientId=<client-id>
        // Replace placeholders with your actual Azure SQL Database server, database name, and managed identity client ID
        String server = System.getenv("AZURE_SQL_SERVER"); // e.g., "myserver.database.windows.net"
        String database = System.getenv("AZURE_SQL_DATABASE"); // e.g., "testdb"
        String msiClientId = System.getenv("AZURE_MANAGED_IDENTITY_CLIENT_ID"); // User-assigned managed identity client ID
        
        // Construct the connection URL with managed identity authentication
        String connectionUrl = String.format(
            "jdbc:sqlserver://%s:1433;databaseName=%s;authentication=ActiveDirectoryMSI;msiClientId=%s;encrypt=true;trustServerCertificate=false;loginTimeout=30;",
            server != null ? server : "your-server.database.windows.net",
            database != null ? database : "testdb",
            msiClientId != null ? msiClientId : "your-managed-identity-client-id"
        );
        
        dataSource.setUrl(connectionUrl);
        
        // Note: Username and password are not needed when using Managed Identity authentication
        // For Service Principal authentication (alternative), use:
        // - authentication=ActiveDirectoryServicePrincipal
        // - Set username to: <client-id>@<tenant-id>
        // - Set password to: <client-secret>
        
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
