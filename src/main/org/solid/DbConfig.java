package org.solid;

/**
 * Simple immutable DB configuration populated from environment variables.
 */
public final class DbConfig {
    public final String url;
    public final String host;
    public final String port;
    public final String dbName;
    public final String user;
    public final String password;

    public DbConfig(String url, String host, String port, String dbName, String user, String password) {
        this.url = url;
        this.host = host;
        this.port = port;
        this.dbName = dbName;
        this.user = user;
        this.password = password;
    }

    public static DbConfig fromEnv() {
        String url = System.getenv("DB_URL");

        String host = System.getenv("DB_HOST");
        if (host == null || host.isEmpty()) host = "localhost";

        String port = System.getenv("DB_PORT");
        if (port == null || port.isEmpty()) port = "5432";

        String dbName = System.getenv("DB_NAME");
        if (dbName == null || dbName.isEmpty()) dbName = "javaDesign";

        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        return new DbConfig(url, host, port, dbName, user, password);
    }
}
