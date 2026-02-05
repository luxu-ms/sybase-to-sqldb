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
        
        // Azure SQL Database connection string with managed identity
        // Format: jdbc:sqlserver://<server>.database.windows.net:1433;database=<database>;encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;Authentication=ActiveDirectoryMSI;
        String server = System.getenv("AZURE_SQL_SERVER"); // e.g., myserver.database.windows.net
        String database = System.getenv("AZURE_SQL_DATABASE"); // e.g., testdb1
        
        // Fallback for local development
        if (server == null) server = "localhost";
        if (database == null) database = "testdb1";
        
        String connectionUrl = String.format(
            "jdbc:sqlserver://%s:1433;database=%s;encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;Authentication=ActiveDirectoryMSI;",
            server, database
        );
        
        // Alternative: Use Service Principal authentication (uncomment and configure)
        // String clientId = System.getenv("AZURE_CLIENT_ID");
        // String tenantId = System.getenv("AZURE_TENANT_ID");
        // String clientSecret = System.getenv("AZURE_CLIENT_SECRET");
        // String connectionUrl = String.format(
        //     "jdbc:sqlserver://%s:1433;database=%s;encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;Authentication=ActiveDirectoryServicePrincipal;",
        //     server, database
        // );
        
        dataSource.setUrl(connectionUrl);
        
        // No username/password needed for managed identity
        // For local development with username/password, set these environment variables:
        // dataSource.setUsername(System.getenv("AZURE_SQL_USERNAME"));
        // dataSource.setPassword(System.getenv("AZURE_SQL_PASSWORD"));
        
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
