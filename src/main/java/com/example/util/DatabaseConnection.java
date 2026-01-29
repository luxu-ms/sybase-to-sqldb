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
        dataSource = new BasicDataSource();
        dataSource.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        
        // Azure SQL Database connection URL
        // Format: jdbc:sqlserver://<server-name>.database.windows.net:1433;database=<database-name>;encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;
        String serverName = System.getenv("AZURE_SQL_SERVER"); // e.g., myserver.database.windows.net
        String databaseName = System.getenv("AZURE_SQL_DATABASE"); // e.g., testdb
        
        // Use passwordless authentication with user-assigned managed identity
        // To use service principal instead, set these environment variables:
        // - AZURE_CLIENT_ID (Application/Client ID)
        // - AZURE_TENANT_ID (Directory/Tenant ID)
        // - AZURE_CLIENT_SECRET (Client secret)
        String connectionUrl = String.format(
            "jdbc:sqlserver://%s:1433;database=%s;encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;Authentication=ActiveDirectoryMSI;",
            serverName != null ? serverName : "localhost.database.windows.net",
            databaseName != null ? databaseName : "testdb"
        );
        
        dataSource.setUrl(connectionUrl);
        
        // No username/password needed for managed identity authentication
        // The Azure Identity SDK automatically handles token acquisition
        
        // Connection pool settings
        dataSource.setInitialSize(5);
        dataSource.setMaxTotal(10);
        dataSource.setMaxIdle(5);
        dataSource.setMinIdle(2);
        
        // Azure SQL Database supports standard validation query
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
