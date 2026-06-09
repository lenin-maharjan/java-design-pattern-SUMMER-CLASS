package org.solid;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * PostgreSQL connector implementation that depends on `DbConfig` and implements
 * `ConnectionProvider` to satisfy DIP.
 */
public class PostgresConnector implements ConnectionProvider {

    private final DbConfig config;

    public PostgresConnector(DbConfig config) {
        this.config = config;
    }

    @Override
    public Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            // driver not present on classpath; DriverManager will report error on connect
        }

        String url = config.url;
        if (url == null || url.isEmpty()) {
            url = String.format("jdbc:postgresql://%s:%s/%s", config.host, config.port, config.dbName);
        }

        return DriverManager.getConnection(url, config.user, config.password);
    }

    public static void closeQuietly(java.lang.AutoCloseable ac) {
        if (ac == null) return;
        try {
            ac.close();
        } catch (Exception ignored) {
        }
    }
}


